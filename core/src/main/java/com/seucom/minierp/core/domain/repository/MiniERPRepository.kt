package com.seucom.minierp.core.domain.repository

import com.seucom.minierp.core.domain.model.LoginModel
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.Flow

interface MiniERPRepository {
    fun login(username: String, password: String): Flow<Resource<LoginModel>>
}