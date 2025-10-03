package com.seucom.minierp.core.domain.model

data class HilangBarangModel(
    val id: String,
    val tanggal: String,
    val gudang: String,
    val totalBiaya: Double,
    val catatan: String?,
    val produk: List<HilangBarangProductModel> = emptyList()
)
