package com.seucom.minierp.core.data.source.remote.request

data class CreateHilangBarangRequest(
    val tanggal: String,
    val gudangId: String,
    val catatan: String?,
    val produk: List<CreateHilangBarangProductRequest>
)

data class CreateHilangBarangProductRequest(
    val id: String,
    val qty: Int,
    val biaya: Double
)

