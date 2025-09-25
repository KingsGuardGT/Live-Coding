package com.seucom.minierp.core.domain.usecase

import com.seucom.minierp.core.domain.model.LoginModel
import com.seucom.minierp.core.domain.repository.MiniERPRepository
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.Flow

class MiniERPUseCaseImpl(
    private val miniERPRepository: MiniERPRepository
): MiniERPUseCase {
    override fun login(
        username: String,
        password: String
    ): Flow<Resource<LoginModel>> =
        miniERPRepository.login(username, password)
}