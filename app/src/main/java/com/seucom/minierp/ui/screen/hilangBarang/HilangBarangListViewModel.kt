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
import java.text.SimpleDateFormat
import java.util.*

class HilangBarangListViewModel(val repository: MiniERPRepository) : ViewModel() {
    private val _transactions = MutableStateFlow<List<HilangBarangModel>>(emptyList())
    val transactions: StateFlow<List<HilangBarangModel>> = _transactions

    private val _selectedDate = MutableStateFlow<Date?>(null)
    val selectedDate: StateFlow<Date?> = _selectedDate

    val isLoading = MutableStateFlow(false)
    val errorMessage = MutableStateFlow<String?>(null)

    fun setDate(date: Date?) {
        _selectedDate.value = date
        fetchTransactions()
    }

    fun fetchTransactions() {
        isLoading.value = true
        errorMessage.value = null
        viewModelScope.launch {
            val dateStr = _selectedDate.value?.let { SimpleDateFormat("yyyy-MM-dd", Locale.US).format(it) }
            repository.getHilangBarangList(dateStr).collectLatest { resource ->
                when (resource) {
                    is Resource.Loading -> isLoading.value = true
                    is Resource.Success -> {
                        _transactions.value = resource.data ?: emptyList()
                        isLoading.value = false
                    }
                    is Resource.Error -> {
                        errorMessage.value = resource.message ?: "Gagal memuat transaksi."
                        isLoading.value = false
                    }
                }
            }
        }
    }
}
