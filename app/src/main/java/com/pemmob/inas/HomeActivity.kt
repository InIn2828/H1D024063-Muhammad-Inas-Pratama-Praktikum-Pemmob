package com.pemmob.inas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pemmob.inas.ui.screen.DaftarProdukScreen
import com.pemmob.inas.ui.screen.DetailProductScreen
import com.pemmob.inas.ui.screen.HubungiKamiScreen
import com.pemmob.inas.ui.theme.JualanTheme
import com.pemmob.inas.viewmodel.ProductViewModel

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JualanTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val productViewModel: ProductViewModel = viewModel()
                    
                    NavHost(navController = navController, startDestination = "daftar_produk") {
                        composable("daftar_produk") {
                            DaftarProdukScreen(
                                viewModel = productViewModel,
                                onNavigateToDetail = { productId ->
                                    navController.navigate("detail/$productId")
                                },
                                onContactUsClick = {
                                    navController.navigate("hubungi_kami")
                                }
                            )
                        }
                        composable(
                            route = "detail/{productId}",
                            arguments = listOf(navArgument("productId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                            DetailProductScreen(
                                productId = productId,
                                viewModel = productViewModel,
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                        composable("hubungi_kami") {
                            HubungiKamiScreen(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
