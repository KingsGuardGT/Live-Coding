package com.seucom.minierp.core.data.source.remote

import com.seucom.minierp.core.data.source.remote.network.ApiService
import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.flowOn

class RemoteDataSource(private val apiService: ApiService) {
    fun login(username: String, password: String): Flow<ApiResponse<LoginResponse>> {
        return channelFlow {
            try {
                val response = apiService.login(username, password)
                send(ApiResponse.Success(response))
            } catch (e: Exception) {
                send(ApiResponse.Error(e.message.toString()))
            }
        }.flowOn(Dispatchers.IO)
    }
}