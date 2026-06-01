package com.smartpark.ui.nav

object Routes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val CLIENT_HOME = "client_home"
    const val OWNER_HOME = "owner_home"
    const val PROFILE = "profile"
    const val LOT_DETAIL = "lot_detail/{lotId}"
    const val MY_RESERVATIONS = "my_reservations"
    const val RESERVATION_DETAIL = "reservation_detail/{reservationId}"
    const val OWNER_LOT_STATS = "owner_lot_stats/{lotId}"

    fun lotDetail(lotId: Int) = "lot_detail/$lotId"
    fun reservationDetail(id: Int) = "reservation_detail/$id"
    fun ownerLotStats(lotId: Int) = "owner_lot_stats/$lotId"
}
