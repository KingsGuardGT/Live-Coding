package com.seucom.minierp.core.domain.usecase

import com.seucom.minierp.core.domain.model.LoginModel
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.Flow

interface MiniERPUseCase {
    fun login(username: String, password: String): Flow<Resource<LoginModel>>
}