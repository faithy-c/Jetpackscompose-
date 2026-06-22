package com.example.faithapp.data

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.faithapp.models.product
import com.example.faithapp.navigation.ROUTE_DASHBOARD
import com.example.faithapp.navigation.ROUTE_VIEW_PRODUCTS
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream

class ProductViewModel: ViewModel(){
    val Cloudinaryurl="https://api.cloudinary.com/v1_1/djkezzzcg/image/upload"
    val uploadPreset="app_images"
    fun uploadProduct(imageurl: Uri?, productname:String, productcategory:String,
                      productquantity:String, productprice:String, productdescription: String,
                      context: Context, navController: NavController){
        viewModelScope.launch (Dispatchers.IO){
            try{
                val uploadedImageUrl=imageurl?.let { uploadtocloudinary(context,it) }
                val ref= FirebaseDatabase.getInstance().getReference().child("Products").push()
                val productdata=mapOf(
                    "id" to ref.key,
                    "productname" to productname,
                    "productcategory" to productcategory,
                    "productquantity" to productquantity,
                    "productprice" to productprice,
                    "productdescription" to productdescription,
                    "imageurl" to uploadedImageUrl
                )
                ref.setValue(productdata).await()
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"Product uploaded successfully",
                        Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_VIEW_PRODUCTS)
                }
                
            }catch (e: Exception){
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"failed to save",
                        Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    fun uploadtocloudinary(context: Context, uri: Uri): String {

        val contentResolver=context.contentResolver
        val inputStream:InputStream?=contentResolver.openInputStream(uri)
        val fileByte=inputStream?.readBytes() ?: throw Exception("Failed to read image")
        val requestBody= MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart("file","image.jpg",
                RequestBody.create("image/*".toMediaTypeOrNull(),
                    fileByte))
            .addFormDataPart("upload_preset",uploadPreset)
            .build()
        val request= Request.Builder().url(Cloudinaryurl).post(requestBody).build()
        val response= OkHttpClient().newCall(request).execute()
        if (!response.isSuccessful)throw Exception("Failed to upload image")
        val responseBody=response.body?.string()
        val secureUrl= Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBody ?:"")?.groupValues?.get(1)
        return secureUrl ?: throw Exception("Failed to get image URL")

    }
    private val _products= mutableStateListOf<product>()
    val products:List<product> get()=_products
    fun fetchProduct(context: Context){
        val ref=FirebaseDatabase.getInstance().getReference().child("Products")
        ref.get().addOnSuccessListener { snapshot->
            _products.clear()
            for(child in snapshot.children){
                val item=child.getValue(product::class.java)
                item?.let {
                    val productwithId=it.copy(productid=child.key)
                    _products.add(productwithId)
                }
            }

        }
            .addOnFailureListener {
                Toast.makeText(context,"failed to fetch products",
                    Toast.LENGTH_LONG).show()
            }
    }
    fun deleteProduct(context: Context, product: product){
        val ref=FirebaseDatabase.getInstance()
            .getReference("Products").child(product.productid!!)
        ref.removeValue().addOnSuccessListener {
            _products.removeAll {it.productid==product.productid}
        }.addOnFailureListener {
            Toast.makeText(context,"failed to delete product",
                Toast.LENGTH_LONG).show()
        }
    }
    fun updateProduct(productId: String,
                      productname:String,
                      productcategory:String,
                      productquantity:String,
                      productprice:String,
                      productdescription: String,
                      context: Context,
                      navController: NavController,
                      imageUri: Uri?){
        viewModelScope.launch (Dispatchers.IO){
            try{
                val uploadedImageUrl=imageUri?.let { uploadtocloudinary(context,it) }
                val updateData=mutableMapOf<String,Any?>(
                    "id" to productId,
                    "productname" to productname,
                    "productcategory" to productcategory,
                    "productquantity" to productquantity,
                    "productprice" to productprice,
                    "productdescription" to productdescription,
                )
                if (uploadedImageUrl!=null){
                    updateData["imageurl"]=uploadedImageUrl
                }
                val ref=FirebaseDatabase.getInstance()
                    .getReference().child("Products").child(productId)
                ref.updateChildren(updateData).await()
                fetchProduct(context)
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"Product updated successfully",
                        Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD)


                }


            }catch (e: Exception){
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"failed to update",
                        Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
