package com.seucom.minierp.core.data.source.remote.network

import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangCreateResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangListResponse
import com.seucom.minierp.core.data.source.remote.response.ProdukListResponse
import com.seucom.minierp.core.data.source.remote.response.GudangListResponse
import com.seucom.minierp.core.data.source.remote.request.CreateHilangBarangRequest
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @FormUrlEncoded
    @POST("api/v1/auth/login")
    suspend fun login(
        @Field("usr_nama") username: String,
        @Field("usr_pswd") password: String
    ): LoginResponse

    @GET("api/v1/hilang-barang")
    suspend fun getHilangBarangList(
        @Query("tanggal") tanggal: String? = null
    ): HilangBarangListResponse

    @POST("api/v1/hilang-barang")
    suspend fun createHilangBarang(
        @Body request: CreateHilangBarangRequest
    ): HilangBarangCreateResponse

    @GET("api/v1/produk")
    suspend fun getProdukList(): ProdukListResponse

    @GET("api/v1/gudang")
    suspend fun getGudangList(): GudangListResponse
}