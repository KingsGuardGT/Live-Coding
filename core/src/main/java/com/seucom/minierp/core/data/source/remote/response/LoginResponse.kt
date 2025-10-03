package com.seucom.minierp.core.data.source.remote.response

import com.google.gson.annotations.SerializedName

data class LoginResponse(

	@field:SerializedName("data")
	val data: LoginData? = null,

	@field:SerializedName("message")
	val message: String? = null,

	@field:SerializedName("status")
	val status: Boolean? = null
)

data class LoginData(

	@field:SerializedName("token")
	val token: String? = null
)

data class HilangBarangTransaction(
    val id: String,
    val date: Long,
    val warehouseId: String,
    val warehouseName: String,
    val notes: String = "",
    val items: List<HilangBarangItem> = emptyList(),
    val totalCost: Double = 0.0
)

data class HilangBarangItem(
    val productId: String,
    val productName: String,
    val qty: Int = 0,
    val cost: Double = 0.0
)
