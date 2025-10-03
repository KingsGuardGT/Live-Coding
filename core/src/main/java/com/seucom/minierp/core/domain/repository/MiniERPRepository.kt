package com.seucom.minierp.core.domain.repository

import com.seucom.minierp.core.domain.model.LoginModel
import com.seucom.minierp.core.domain.model.HilangBarangModel
import com.seucom.minierp.core.domain.model.HilangBarangCreateResult
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.Flow
import com.seucom.minierp.core.data.source.remote.response.ProdukResponse
import com.seucom.minierp.core.data.source.remote.response.GudangResponse

interface MiniERPRepository {
    fun login(username: String, password: String): Flow<Resource<LoginModel>>
    fun getHilangBarangList(tanggal: String? = null): Flow<Resource<List<HilangBarangModel>>>
    fun createHilangBarang(request: com.seucom.minierp.core.data.source.remote.request.CreateHilangBarangRequest): Flow<Resource<HilangBarangCreateResult>>
    fun getProdukList(): Flow<Resource<List<ProdukResponse>>>
    fun getGudangList(): Flow<Resource<List<GudangResponse>>>
}