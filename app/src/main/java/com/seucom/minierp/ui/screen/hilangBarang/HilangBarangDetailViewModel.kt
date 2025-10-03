package com.seucom.minierp.ui.screen.hilangBarang

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.seucom.minierp.core.domain.repository.MiniERPRepository
import com.seucom.minierp.core.domain.model.HilangBarangModel
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HilangBarangDetailViewModel(private val repository: MiniERPRepository) : ViewModel() {
    private val _detail = MutableStateFlow<HilangBarangModel?>(null)
    val detail: StateFlow<HilangBarangModel?> = _detail

    val isLoading = MutableStateFlow(false)
    val errorMessage = MutableStateFlow<String?>(null)

    fun fetchDetail(id: String) {
        isLoading.value = true
        errorMessage.value = null
        viewModelScope.launch {
            repository.getHilangBarangList().collectLatest { resource ->
                when (resource) {
                    is Resource.Loading -> isLoading.value = true
                    is Resource.Success -> {
                        _detail.value = resource.data?.find { it.id == id }
                        isLoading.value = false
                    }
                    is Resource.Error -> {
                        errorMessage.value = resource.message ?: "Gagal memuat detail."
                        isLoading.value = false
                    }
                }
            }
        }
    }
}
