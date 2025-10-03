package com.seucom.minierp.core.data.source.remote.response

import kotlinx.serialization.EncodeDefault

data class ProdukResponse(
    val id: String,
    val kode: String,
    val nama: String,
    val hargaDefault: Double,
    val hargaMinimum: Double,
    val hargaMaksimum: Double
)

