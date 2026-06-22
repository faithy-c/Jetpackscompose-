package com.example.faithapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.faithapp.ui.theme.screens.Register.RegisterScreen
import com.example.faithapp.ui.theme.screens.homescreen.Homescreen
import com.example.faithapp.ui.theme.screens.loginscreen.Loginscreen
import com.example.faithapp.ui.theme.screens.dash.DashScreen
import com.example.faithapp.ui.theme.screens.splashscreen.SplashScreen
import com.example.faithapp.ui.theme.screens.intentscreen.IntentScreen
import com.example.faithapp.ui.theme.screens.calc.Calc
import com.example.faithapp.ui.theme.screens.productscreen.AddProductScreen
import com.example.faithapp.ui.theme.screens.productscreen.UpdateProductScreen
import com.example.faithapp.ui.theme.screens.productscreen.ViewProductsScreen
import com.example.faithapp.ui.theme.screens.safaricom.SafaricomScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH,
) {
    NavHost(modifier = modifier, navController = navController, startDestination = startDestination){
        composable(ROUTE_SPLASH){
            SplashScreen(navController = navController)
        }
        composable(Route_Home){
            Homescreen(navController = navController)
        }
        composable (ROUTE_REGISTER){
            RegisterScreen(navController = navController)
        }
        composable(ROUTE_LOGIN){
            Loginscreen(navController = navController)
        }
        composable(ROUTE_DASHBOARD){
            DashScreen(navController = navController)
        }
        composable(ROUTE_INTENT){
            IntentScreen(navController = navController)
        }
        composable(ROUTE_CALC){
            Calc(navController = navController)
        }
        composable(ROUTE_SAFARICOM){
            SafaricomScreen(navController = navController)
        }
        composable(ROUTE_ADD_PRODUCT){
            AddProductScreen(navController = navController)
        }
        composable(ROUTE_VIEW_PRODUCTS){
            ViewProductsScreen(navController = navController)
        }
        composable(ROUTE_UPDATE_PRODUCT + "/{productId}"){ backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            UpdateProductScreen(navController = navController, productId = productId)
        }
    }

}
