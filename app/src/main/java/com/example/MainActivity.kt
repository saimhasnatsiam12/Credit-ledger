package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.repository.LedgerRepository
import com.example.ui.screens.BackupScreen
import com.example.ui.screens.CustomerDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.UserGuideScreen
import com.example.ui.theme.CreditLedgerTheme
import com.example.ui.viewmodel.BackupViewModel
import com.example.ui.viewmodel.CustomerDetailViewModel
import com.example.ui.viewmodel.HomeViewModel
import com.example.util.AppLanguage
import com.example.util.ProvideAppLanguage

private const val ROUTE_HOME = "home"
private const val ROUTE_CUSTOMER_DETAIL = "customer/{customerId}"
private const val ROUTE_BACKUP = "backup"
private const val ROUTE_GUIDE = "guide"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        val repository = (application as CreditLedgerApp).repository
        setContent {
            val appLanguage by repository.appLanguage.collectAsStateWithLifecycle(
                initialValue = AppLanguage.BANGLA
            )
            ProvideAppLanguage(language = appLanguage) {
                CreditLedgerTheme {
                    CreditLedgerNavGraph(repository = repository)
                }
            }
        }
    }
}

@Composable
private fun CreditLedgerNavGraph(repository: LedgerRepository) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTE_HOME
    ) {
        composable(route = ROUTE_HOME) {
            val homeViewModel: HomeViewModel = viewModel(
                factory = HomeViewModel.Factory(repository)
            )
            HomeScreen(
                viewModel = homeViewModel,
                onCustomerClick = { customerId ->
                    navController.navigate("customer/$customerId")
                },
                onOpenBackup = {
                    navController.navigate(ROUTE_BACKUP)
                },
                onOpenGuide = {
                    navController.navigate(ROUTE_GUIDE)
                }
            )
        }

        composable(
            route = ROUTE_CUSTOMER_DETAIL,
            arguments = listOf(navArgument("customerId") { type = NavType.LongType })
        ) { backStackEntry ->
            val customerId = backStackEntry.arguments?.getLong("customerId") ?: return@composable
            val detailViewModel: CustomerDetailViewModel = viewModel(
                key = "customer_$customerId",
                factory = CustomerDetailViewModel.Factory(
                    customerId = customerId,
                    repository = repository
                )
            )
            CustomerDetailScreen(
                viewModel = detailViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(route = ROUTE_BACKUP) {
            val backupViewModel: BackupViewModel = viewModel(
                factory = BackupViewModel.Factory(repository)
            )
            BackupScreen(
                viewModel = backupViewModel,
                onNavigateBack = { navController.popBackStack() },
                onOpenGuide = { navController.navigate(ROUTE_GUIDE) }
            )
        }

        composable(route = ROUTE_GUIDE) {
            UserGuideScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
