package com.seucom.minierp.core.domain.model

data class LoginModel(
	val data: LoginDataModel,
	val message: String,
	val status: Boolean
)

data class LoginDataModel(
	val token: String
) {
	companion object {
		val EMPTY = LoginDataModel(token = "")
	}
}

