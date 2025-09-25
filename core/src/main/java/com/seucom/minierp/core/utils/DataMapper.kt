package com.seucom.minierp.core.utils

import com.seucom.minierp.core.data.source.remote.response.LoginData
import com.seucom.minierp.core.data.source.remote.response.LoginResponse
import com.seucom.minierp.core.domain.model.LoginDataModel
import com.seucom.minierp.core.domain.model.LoginModel

object DataMapper {
    fun LoginResponse.toDomain(): LoginModel =
        LoginModel(
            status = status ?: false,
            message = message.orEmpty(),
            data = data?.toDomain() ?: LoginDataModel.EMPTY
        )

    fun LoginData.toDomain(): LoginDataModel =
        LoginDataModel(
            token = token.orEmpty()
        )
}