package com.seucom.minierp.core.domain.model

data class HilangBarangProductModel(
    val id: String,
    val kode: String?,
    val nama: String?,
    val qty: Int,
    val biaya: Double
)

