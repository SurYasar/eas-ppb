package com.fitforge.app.ui.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object RoleSelection : Screen("role_selection")

    // Staff flow
    data object Home : Screen("home")
    data object AddMember : Screen("add_member")
    data object MemberCard : Screen("member_card/{memberId}") {
        fun createRoute(memberId: Int) = "member_card/$memberId"
    }

    // Member flow
    data object MemberSelect : Screen("member_select")
    data object MemberDashboard : Screen("member_dashboard/{memberId}") {
        fun createRoute(memberId: Int) = "member_dashboard/$memberId"
    }

    // Shared screens (used by both flows)
    data object AddVisit : Screen("add_visit/{memberId}") {
        fun createRoute(memberId: Int) = "add_visit/$memberId"
    }
    data object VisitHistory : Screen("visit_history/{memberId}") {
        fun createRoute(memberId: Int) = "visit_history/$memberId"
    }
    data object Reward : Screen("reward/{memberId}") {
        fun createRoute(memberId: Int) = "reward/$memberId"
    }
}
