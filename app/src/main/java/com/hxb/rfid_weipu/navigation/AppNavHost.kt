package com.hxb.rfid_weipu.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hxb.rfid_weipu.feature.home.presentation.HomeScreen
import com.hxb.rfid_weipu.feature.inbound.presentation.InboundScreen
import com.hxb.rfid_weipu.feature.inventory.presentation.InventoryScreen
import com.hxb.rfid_weipu.feature.login.presentation.LoginScreen
import com.hxb.rfid_weipu.feature.outbound.presentation.OutboundScreen
import com.hxb.rfid_weipu.feature.query.presentation.QueryScreen
import com.hxb.rfid_weipu.feature.settings.presentation.SettingsScreen

/**
 * 应用导航图：登录 -> 主菜单 -> 各业务页面
 * 登录成功后移除登录页，登出后移除主菜单，避免返回键回到已失效的页面
 */
@Composable
fun AppNavHost(onExit: () -> Unit) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = LoginRoute) {
        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(HomeRoute) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                },
                onExitClick = onExit
            )
        }
        composable<HomeRoute> {
            HomeScreen(
                onInboundClick = { navController.navigate(InboundRoute) },
                onOutboundClick = { navController.navigate(OutboundRoute) },
                onInventoryClick = { navController.navigate(InventoryRoute) },
                onQueryClick = { navController.navigate(QueryRoute) },
                onSettingsClick = { navController.navigate(SettingsRoute) },
                onLogoutClick = {
                    navController.navigate(LoginRoute) {
                        popUpTo<HomeRoute> { inclusive = true }
                    }
                }
            )
        }
        composable<InboundRoute> {
            InboundScreen(onBackClick = { navController.navigateUp() })
        }
        composable<OutboundRoute> {
            OutboundScreen(onBackClick = { navController.navigateUp() })
        }
        composable<InventoryRoute> {
            InventoryScreen(onBackClick = { navController.navigateUp() })
        }
        composable<QueryRoute> {
            QueryScreen(onBackClick = { navController.navigateUp() })
        }
        composable<SettingsRoute> {
            SettingsScreen(onBackClick = { navController.navigateUp() })
        }
    }
}
