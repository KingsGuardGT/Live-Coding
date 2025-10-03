package com.seucom.minierp.core.data.source

import com.seucom.minierp.core.data.source.remote.ApiResponse
import com.seucom.minierp.core.data.source.remote.RemoteDataSource
import com.seucom.minierp.core.data.source.remote.response.ProdukListResponse
import com.seucom.minierp.core.data.source.remote.response.GudangListResponse
import com.seucom.minierp.core.data.source.remote.response.ProdukResponse
import com.seucom.minierp.core.data.source.remote.response.GudangResponse
import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangListResponse
import com.seucom.minierp.core.data.source.remote.response.HilangBarangCreateResponse
import com.seucom.minierp.core.data.source.remote.request.CreateHilangBarangRequest
import com.seucom.minierp.core.domain.model.LoginModel
import com.seucom.minierp.core.domain.model.HilangBarangModel
import com.seucom.minierp.core.domain.model.HilangBarangCreateResult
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

    override fun getHilangBarangList(tanggal: String?): Flow<Resource<List<HilangBarangModel>>> {
        return object : NetworkBoundResource<List<HilangBarangModel>, HilangBarangListResponse>() {
            override fun createCall(): Flow<ApiResponse<HilangBarangListResponse>> =
                remoteDataSource.getHilangBarangList(tanggal)

            override fun loadData(data: HilangBarangListResponse): List<HilangBarangModel> =
                data.data?.map { it.toDomain() } ?: emptyList()

        }.asFlow()
    }

    override fun createHilangBarang(request: CreateHilangBarangRequest): Flow<Resource<HilangBarangCreateResult>> {
        return object : NetworkBoundResource<HilangBarangCreateResult, HilangBarangCreateResponse>() {
            override fun createCall(): Flow<ApiResponse<HilangBarangCreateResponse>> =
                remoteDataSource.createHilangBarang(request)

            override fun loadData(data: HilangBarangCreateResponse): HilangBarangCreateResult =
                data.toDomain()

        }.asFlow()
    }

    override fun getProdukList(): Flow<Resource<List<ProdukResponse>>> {
        return object : NetworkBoundResource<List<ProdukResponse>, ProdukListResponse>() {
            override fun createCall() = remoteDataSource.getProdukList()
            override fun loadData(data: ProdukListResponse): List<ProdukResponse> = data.data ?: emptyList()
        }.asFlow()
    }

    override fun getGudangList(): Flow<Resource<List<GudangResponse>>> {
        return object : NetworkBoundResource<List<GudangResponse>, GudangListResponse>() {
            override fun createCall() = remoteDataSource.getGudangList()
            override fun loadData(data: GudangListResponse): List<GudangResponse> = data.data ?: emptyList()
        }.asFlow()
    }
}