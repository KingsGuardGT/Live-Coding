package com.seucom.minierp.ui.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.seucom.minierp.core.domain.usecase.MiniERPUseCase
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val mMiniERPUseCase: MiniERPUseCase): ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun login(
        username: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            mMiniERPUseCase.login(username, password)
                .collect { result ->
                    _isLoading.value = result is Resource.Loading
                    when (result) {
                        is Resource.Loading -> {}
                        is Resource.Success -> {
                            onSuccess()
                        }
                        is Resource.Error -> {
                            onError(result.message.toString())
                        }
                    }
                }
        }
    }
}