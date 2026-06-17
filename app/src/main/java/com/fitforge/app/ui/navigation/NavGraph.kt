package com.fitforge.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.fitforge.app.ui.screen.AddMemberScreen
import com.fitforge.app.ui.screen.AddVisitScreen
import com.fitforge.app.ui.screen.HomeScreen
import com.fitforge.app.ui.screen.MemberCardScreen
import com.fitforge.app.ui.screen.MemberDashboardScreen
import com.fitforge.app.ui.screen.MemberSelectScreen
import com.fitforge.app.ui.screen.RewardScreen
import com.fitforge.app.ui.screen.RoleSelectionScreen
import com.fitforge.app.ui.screen.SplashScreen
import com.fitforge.app.ui.screen.VisitHistoryScreen
import com.fitforge.app.ui.viewmodel.GymViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: GymViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // ========== Splash ==========
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.RoleSelection.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // ========== Role Selection ==========
        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onStaffSelected = {
                    navController.navigate(Screen.Home.route)
                },
                onMemberSelected = {
                    navController.navigate(Screen.MemberSelect.route)
                }
            )
        }

        // ========== Staff Flow ==========
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onAddMember = {
                    navController.navigate(Screen.AddMember.route)
                },
                onMemberClick = { memberId ->
                    navController.navigate(Screen.MemberCard.createRoute(memberId))
                }
            )
        }

        composable(Screen.AddMember.route) {
            AddMemberScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.MemberCard.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            MemberCardScreen(
                memberId = memberId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onCheckIn = { id ->
                    navController.navigate(Screen.AddVisit.createRoute(id))
                },
                onViewHistory = { id ->
                    navController.navigate(Screen.VisitHistory.createRoute(id))
                },
                onViewRewards = { id ->
                    navController.navigate(Screen.Reward.createRoute(id))
                }
            )
        }

        // ========== Member Flow ==========
        composable(Screen.MemberSelect.route) {
            MemberSelectScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onMemberSelected = { memberId ->
                    navController.navigate(Screen.MemberDashboard.createRoute(memberId))
                }
            )
        }

        composable(
            route = Screen.MemberDashboard.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            MemberDashboardScreen(
                memberId = memberId,
                viewModel = viewModel,
                onNavigateBack = {
                    // Go all the way back to role selection
                    navController.popBackStack(Screen.RoleSelection.route, inclusive = false)
                },
                onCheckIn = { id ->
                    navController.navigate(Screen.AddVisit.createRoute(id))
                },
                onViewHistory = { id ->
                    navController.navigate(Screen.VisitHistory.createRoute(id))
                },
                onViewRewards = { id ->
                    navController.navigate(Screen.Reward.createRoute(id))
                }
            )
        }

        // ========== Shared Screens ==========
        composable(
            route = Screen.AddVisit.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            AddVisitScreen(
                memberId = memberId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.VisitHistory.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            VisitHistoryScreen(
                memberId = memberId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Reward.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            RewardScreen(
                memberId = memberId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
