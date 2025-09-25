package com.seucom.minierp.core.data.source

import com.seucom.minierp.core.data.source.remote.ApiResponse
import com.seucom.minierp.core.data.source.remote.RemoteDataSource
import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import com.seucom.minierp.core.domain.model.LoginModel
import com.seucom.minierp.core.domain.repository.MiniERPRepository
import com.seucom.minierp.core.utils.DataMapper.toDomain
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.Flow

class MiniERPRepositoryImpl(
    private val remoteDataSource: RemoteDataSource
): MiniERPRepository {
    override fun login(username: String, password: String): Flow<Resource<LoginModel>> {
        return object : NetworkBoundResource<LoginModel, LoginResponse>() {
            override fun createCall(): Flow<ApiResponse<LoginResponse>> =
                remoteDataSource.login(username, password)

            override fun loadData(data: LoginResponse): LoginModel =
                data.toDomain()

        }.asFlow()
    }
}