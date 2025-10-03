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

object HilangBarangList : MiniERPNavigation {
    override val route = "hilang_barang/list"
}

object HilangBarangCreate : MiniERPNavigation {
    override val route = "hilang_barang/create"
}

object HilangBarangView : MiniERPNavigation {
    override val route = "hilang_barang/view/{transactionId}"
    fun createRoute(transactionId: String) = "hilang_barang/view/$transactionId"
}
