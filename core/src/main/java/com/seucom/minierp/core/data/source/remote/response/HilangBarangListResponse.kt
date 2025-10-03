package com.seucom.minierp.core.data.source.remote.response

data class HilangBarangListResponse(
    val data: List<HilangBarangItemResponse>?
)

data class HilangBarangItemResponse(
    val id: String,
    val tanggal: String,
    val gudang: String,
    val totalBiaya: Double,
    val catatan: String?,
    val produk: List<HilangBarangProductResponse>? = null
)

data class HilangBarangProductResponse(
    val id: String,
    val kode: String?,
    val nama: String?,
    val qty: Int,
    val biaya: Double
)
