package com.seucom.minierp.core.data.source.remote.network

import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {
    @FormUrlEncoded
    @POST("api/v1/auth/login")
    suspend fun login(
        @Field("usr_nama") username: String,
        @Field("usr_password") password: String
    ): LoginResponse
}