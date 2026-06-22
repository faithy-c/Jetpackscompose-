package com.example.faithapp.ui.theme.screens.productscreen

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.faithapp.data.ProductViewModel

import androidx.compose.ui.res.painterResource
import com.example.faithapp.models.product
import com.google.firebase.database.FirebaseDatabase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateProductScreen(navController: NavController, productId: String) {
    var productName by remember { mutableStateOf("") }
    var productQuantity by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productDescription by remember { mutableStateOf("") }
    var productCategory by remember { mutableStateOf("") }
    var existingImageUrl by remember { mutableStateOf("") }

    val context = navController.context

    LaunchedEffect(productId) {
        val ref = FirebaseDatabase.getInstance().getReference().child("Products").child(productId)
        ref.get().addOnSuccessListener { snapshot ->
            val product = snapshot.getValue(product::class.java)
            if (product != null) {
                productName = product.productname ?: ""
                productCategory = product.productcategory ?: ""
                productQuantity = product.productquantity ?: ""
                productPrice = product.productprice ?: ""
                productDescription = product.productdescription ?: ""
                existingImageUrl = product.imageurl ?: ""
            }
        }.addOnFailureListener {
            Toast.makeText(context, "Failed to fetch product", Toast.LENGTH_SHORT).show()
        }
    }

    val imageUri = rememberSaveable { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { imageUri.value = it }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Update Product", 
                        color = Color.White, 
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    ) 
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Edit Details",
                fontSize = 40.sp,
                fontFamily = FontFamily.Cursive,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Product Image Field
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.DarkGray)
                    .clickable { launcher.launch("image/*") }
                    .border(2.dp, Color.Red, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (imageUri.value != null) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.AddAPhoto,
                            contentDescription = null,
                            tint = Color.Green,
                            modifier = Modifier.size(48.dp)
                        )
                        Text("Photo Selected", fontSize = 10.sp, color = Color.Green)
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.AddAPhoto,
                            contentDescription = null,
                            tint = Color.LightGray,
                            modifier = Modifier.size(48.dp)
                        )
                        Text("Update Image", fontSize = 10.sp, color = Color.LightGray)
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            val textFieldColors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Red,
                unfocusedBorderColor = Color.DarkGray,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedLabelColor = Color.Red,
                unfocusedLabelColor = Color.LightGray,
                cursorColor = Color.Red
            )

            OutlinedTextField(
                value = productName,
                onValueChange = { productName = it },
                label = { Text("Product Name") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(8.dp),
                colors = textFieldColors
            )

            OutlinedTextField(
                value = productCategory,
                onValueChange = { productCategory = it },
                label = { Text("Category") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(8.dp),
                colors = textFieldColors
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = productPrice,
                    onValueChange = { productPrice = it },
                    label = { Text("Price (Ksh)") },
                    modifier = Modifier.weight(1f).padding(vertical = 8.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = textFieldColors,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                OutlinedTextField(
                    value = productQuantity,
                    onValueChange = { productQuantity = it },
                    label = { Text("Quantity") },
                    modifier = Modifier.weight(1f).padding(vertical = 8.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = textFieldColors,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }

            OutlinedTextField(
                value = productDescription,
                onValueChange = { productDescription = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(120.dp),
                shape = RoundedCornerShape(8.dp),
                colors = textFieldColors,
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = {
                    val updateproduct= ProductViewModel()
                    updateproduct.updateProduct(
                        productId,
                        productName,
                        productCategory,
                        productQuantity,
                        productPrice,
                        productDescription,
                        context = context,
                        navController = navController,
                        imageUri.value
                    )
                },
                modifier = Modifier.fillMaxWidth().height(55.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("UPDATE PRODUCT", fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(15.dp))

            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "Cancel and go back",
                    fontSize = 16.sp,
                    color = Color.LightGray
                )
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UpdateProductScreenPreview() {
    UpdateProductScreen(rememberNavController(), productId = "")
}
