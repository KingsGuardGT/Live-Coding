package com.seucom.minierp.core.utils

import com.seucom.minierp.core.data.source.remote.response.LoginData
import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import com.seucom.minierp.core.domain.model.LoginDataModel
import com.seucom.minierp.core.domain.model.LoginModel
import com.seucom.minierp.core.data.source.remote.response.HilangBarangItemResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangCreateResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangProductResponse
import com.seucom.minierp.core.domain.model.HilangBarangModel
import com.seucom.minierp.core.domain.model.HilangBarangCreateResult
import com.seucom.minierp.core.domain.model.HilangBarangProductModel

object DataMapper {
    fun LoginResponse.toDomain(): LoginModel =
        LoginModel(
            status = status ?: false,
            message = message.orEmpty(),
            data = data?.toDomain() ?: LoginDataModel.EMPTY
        )

    fun LoginData.toDomain(): LoginDataModel =
        LoginDataModel(
            token = token.orEmpty()
        )

    fun HilangBarangItemResponse.toDomain(): HilangBarangModel =
        HilangBarangModel(
            id = id,
            tanggal = tanggal,
            gudang = gudang,
            totalBiaya = totalBiaya,
            catatan = catatan,
            produk = produk?.map { it.toDomain() } ?: emptyList()
        )

    fun HilangBarangCreateResponse.toDomain(): HilangBarangCreateResult =
        HilangBarangCreateResult(
            id = data?.id
        )

    fun HilangBarangProductResponse.toDomain(): HilangBarangProductModel =
        HilangBarangProductModel(
            id = id,
            kode = kode,
            nama = nama,
            qty = qty,
            biaya = biaya
        )
}