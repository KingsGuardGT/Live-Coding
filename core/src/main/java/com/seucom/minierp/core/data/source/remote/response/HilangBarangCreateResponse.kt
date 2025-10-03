package com.seucom.minierp.core.data.source.remote.response

data class HilangBarangCreateResponse(
    val status: Boolean,
    val message: String,
    val data: HilangBarangCreatedData?
)

data class HilangBarangCreatedData(
    val id: String?
)

