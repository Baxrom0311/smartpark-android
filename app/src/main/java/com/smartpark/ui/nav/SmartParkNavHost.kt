package com.smartpark.ui.nav

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.smartpark.ui.auth.LoginScreen
import com.smartpark.ui.auth.RegisterScreen
import com.smartpark.ui.client.LotDetailScreen
import com.smartpark.ui.client.LotsListScreen
import com.smartpark.ui.client.MyReservationsScreen
import com.smartpark.ui.client.ReservationDetailScreen
import com.smartpark.ui.home.ProfileScreen
import com.smartpark.ui.home.SessionState
import com.smartpark.ui.home.SessionViewModel
import com.smartpark.ui.owner.OwnerLotStatsScreen
import com.smartpark.ui.owner.OwnerLotsScreen

@Composable
fun SmartParkNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) { SplashRoute(navController) }
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoggedIn = { session ->
                    val target = roleHome(session.role)
                    navController.navigate(target) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onRegisterClick = { navController.navigate(Routes.REGISTER) }
            )
        }
        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegistered = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.REGISTER) { inclusive = true }
                    }
                },
                onLoginClick = { navController.popBackStack() }
            )
        }
        composable(Routes.CLIENT_HOME) {
            LotsListScreen(
                onLotClick = { lotId ->
                    navController.navigate(Routes.lotDetail(lotId))
                },
                onMyReservationsClick = {
                    navController.navigate(Routes.MY_RESERVATIONS)
                },
                onProfileClick = {
                    navController.navigate(Routes.PROFILE)
                }
            )
        }
        composable(
            route = Routes.LOT_DETAIL,
            arguments = listOf(navArgument("lotId") { type = NavType.IntType })
        ) {
            LotDetailScreen(
                onBack = { navController.popBackStack() },
                onReserved = { reservationId ->
                    navController.navigate(Routes.reservationDetail(reservationId)) {
                        popUpTo(Routes.CLIENT_HOME)
                    }
                }
            )
        }
        composable(
            route = Routes.RESERVATION_DETAIL,
            arguments = listOf(navArgument("reservationId") { type = NavType.IntType })
        ) {
            ReservationDetailScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.MY_RESERVATIONS) {
            MyReservationsScreen(
                onBack = { navController.popBackStack() },
                onReservationClick = { reservationId ->
                    navController.navigate(Routes.reservationDetail(reservationId))
                }
            )
        }
        composable(Routes.OWNER_HOME) {
            OwnerLotsScreen(
                onLotClick = { lotId ->
                    navController.navigate(Routes.ownerLotStats(lotId))
                },
                onProfileClick = {
                    navController.navigate(Routes.PROFILE)
                }
            )
        }
        composable(
            route = Routes.OWNER_LOT_STATS,
            arguments = listOf(navArgument("lotId") { type = NavType.IntType })
        ) {
            OwnerLotStatsScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.PROFILE) {
            ProfileScreen(
                title = "Profil",
                onBack = { navController.popBackStack() },
                onLoggedOut = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            )
        }
    }
}

private fun roleHome(role: String): String =
    if (role == "owner" || role == "admin") Routes.OWNER_HOME else Routes.CLIENT_HOME

@Composable
private fun SplashRoute(
    navController: NavHostController,
    viewModel: SessionViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        when (val s = state) {
            SessionState.Loading -> Unit
            SessionState.Unauthenticated -> {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.SPLASH) { inclusive = true }
                }
            }
            is SessionState.Authenticated -> {
                navController.navigate(roleHome(s.session.role)) {
                    popUpTo(Routes.SPLASH) { inclusive = true }
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}
