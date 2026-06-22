package com.example.faithapp.ui.theme.screens.productscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import coil3.compose.AsyncImage
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.faithapp.R
import com.example.faithapp.data.ProductViewModel
import com.example.faithapp.models.product
import com.example.faithapp.navigation.ROUTE_UPDATE_PRODUCT

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewProductsScreen(navController: NavController) {
    val context = LocalContext.current
    val productViewModel = remember { ProductViewModel() }
    val products = productViewModel.products

    LaunchedEffect(Unit) {
        productViewModel.fetchProduct(context)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Product Inventory", 
                        color = Color.White, 
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    ) 
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }
            )
        },
        containerColor = Color.Black
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Available Items",
                fontSize = 40.sp,
                fontFamily = FontFamily.Cursive,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(products.toList()) { product ->
                    ProductItem(product, productViewModel, navController)
                }
            }
        }
    }
}

@Composable
fun ProductItem(product: product, viewModel: ProductViewModel, navController: NavController) {
    val context = LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(containerColor = Color.DarkGray),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product Image
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = product.imageurl,
                    contentDescription = product.productname,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.image)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = product.productname ?: "", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text(text = product.productcategory ?: "", fontSize = 14.sp, color = Color.LightGray)
                Spacer(modifier = Modifier.height(4.dp))
                Row {
                    Text(text = "Ksh ${product.productprice}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Red)
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(text = "Qty: ${product.productquantity}", fontSize = 14.sp, color = Color.LightGray)
                }
            }
            
            Column(horizontalAlignment = Alignment.End) {
                IconButton(onClick = { navController.navigate(ROUTE_UPDATE_PRODUCT + "/${product.productid}") }) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Green)
                }
                IconButton(onClick = {
                    viewModel.deleteProduct(context, product)
                }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete",
                        tint = Color.Red)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ViewProductsScreenPreview() {
    ViewProductsScreen(rememberNavController())
}
