package com.seucom.minierp.core.data.source.remote

import com.seucom.minierp.core.data.source.remote.network.ApiService
import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangListResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangCreateResponse
import com.seucom.minierp.core.data.source.remote.response.ProdukListResponse
import com.seucom.minierp.core.data.source.remote.response.GudangListResponse
import com.seucom.minierp.core.data.source.remote.request.CreateHilangBarangRequest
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

    fun getHilangBarangList(tanggal: String? = null): Flow<ApiResponse<HilangBarangListResponse>> {
        return channelFlow {
            try {
                val response = apiService.getHilangBarangList(tanggal)
                send(ApiResponse.Success(response))
            } catch (e: Exception) {
                send(ApiResponse.Error(e.message.toString()))
            }
        }.flowOn(Dispatchers.IO)
    }

    fun createHilangBarang(request: CreateHilangBarangRequest): Flow<ApiResponse<HilangBarangCreateResponse>> {
        return channelFlow {
            try {
                val response = apiService.createHilangBarang(request)
                send(ApiResponse.Success(response))
            } catch (e: Exception) {
                send(ApiResponse.Error(e.message.toString()))
            }
        }.flowOn(Dispatchers.IO)
    }

    fun getProdukList(): Flow<ApiResponse<ProdukListResponse>> {
        return channelFlow {
            try {
                val response = apiService.getProdukList()
                send(ApiResponse.Success(response))
            } catch (e: Exception) {
                send(ApiResponse.Error(e.message.toString()))
            }
        }.flowOn(Dispatchers.IO)
    }

    fun getGudangList(): Flow<ApiResponse<GudangListResponse>> {
        return channelFlow {
            try {
                val response = apiService.getGudangList()
                send(ApiResponse.Success(response))
            } catch (e: Exception) {
                send(ApiResponse.Error(e.message.toString()))
            }
        }.flowOn(Dispatchers.IO)
    }
}