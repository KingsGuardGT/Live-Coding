package com.seucom.minierp.ui.navigation

interface MiniERPNavigation {
    val route: String
}

object Login: MiniERPNavigation {
    override val route = "login"
}

object Main: MiniERPNavigation {
    override val route = "main"
}