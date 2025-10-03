package com.seucom.minierp.ui.screen.hilangBarang

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.seucom.minierp.core.data.source.remote.request.CreateHilangBarangRequest
import com.seucom.minierp.core.data.source.remote.request.CreateHilangBarangProductRequest
import com.seucom.minierp.core.data.source.remote.response.GudangResponse
import com.seucom.minierp.core.data.source.remote.response.ProdukResponse
import com.seucom.minierp.core.domain.repository.MiniERPRepository
import com.seucom.minierp.core.vo.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class HilangBarangCreateViewModel(private val repository: MiniERPRepository) : ViewModel() {
    val selectedGudang = MutableStateFlow<String?>(null)
    val selectedDate = MutableStateFlow(Date())
    val catatan = MutableStateFlow("")
    val selectedProducts = MutableStateFlow<List<CreateHilangBarangProductRequest>>(emptyList())
    val isSaving = MutableStateFlow(false)
    val saveSuccess = MutableStateFlow<Boolean?>(null)
    val isLoading = MutableStateFlow(false)
    val errorMessage = MutableStateFlow<String?>(null)
    val produkList = MutableStateFlow<List<ProdukResponse>>(emptyList())
    val gudangList = MutableStateFlow<List<GudangResponse>>(emptyList())
    val sessionExpired = MutableStateFlow(false)

    fun updateProductQtyAndBiaya(productId: String, qty: Int, biaya: Double) {
        selectedProducts.value = selectedProducts.value.map {
            if (it.id == productId) it.copy(qty = qty, biaya = biaya) else it
        }
    }
    fun removeProduct(productId: String) {
        selectedProducts.value = selectedProducts.value.filterNot { it.id == productId }
    }
    fun saveTransaction() {
        val gudangId = selectedGudang.value ?: return
        val dateStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(selectedDate.value)
        val request = CreateHilangBarangRequest(
            tanggal = dateStr,
            gudangId = gudangId,
            catatan = catatan.value,
            produk = selectedProducts.value
        )
        isSaving.value = true
        errorMessage.value = null
        sessionExpired.value = false
        viewModelScope.launch {
            repository.createHilangBarang(request).collectLatest { resource ->
                when (resource) {
                    is Resource.Loading -> isSaving.value = true
                    is Resource.Success -> {
                        saveSuccess.value = true
                        isSaving.value = false
                    }
                    is Resource.Error -> {
                        val msg = resource.message ?: "Gagal menyimpan transaksi."
                        errorMessage.value = msg
                        sessionExpired.value = msg.contains("401") || msg.contains("Unauthorized", ignoreCase = true)
                        saveSuccess.value = false
                        isSaving.value = false
                    }
                }
            }
        }
    }
    fun fetchProdukList() {
        isLoading.value = true
        errorMessage.value = null
        sessionExpired.value = false
        viewModelScope.launch {
            repository.getProdukList().collectLatest { resource ->
                when (resource) {
                    is Resource.Loading -> isLoading.value = true
                    is Resource.Success -> {
                        produkList.value = resource.data ?: emptyList()
                        isLoading.value = false
                    }
                    is Resource.Error -> {
                        val msg = resource.message ?: "Gagal memuat produk."
                        errorMessage.value = msg
                        sessionExpired.value = msg.contains("401") || msg.contains("Unauthorized", ignoreCase = true)
                        isLoading.value = false
                    }
                }
            }
        }
    }
    fun fetchGudangList() {
        isLoading.value = true
        errorMessage.value = null
        sessionExpired.value = false
        viewModelScope.launch {
            repository.getGudangList().collectLatest { resource ->
                when (resource) {
                    is Resource.Loading -> isLoading.value = true
                    is Resource.Success -> {
                        gudangList.value = resource.data ?: emptyList()
                        isLoading.value = false
                    }
                    is Resource.Error -> {
                        val msg = resource.message ?: "Gagal memuat gudang."
                        errorMessage.value = msg
                        sessionExpired.value = msg.contains("401") || msg.contains("Unauthorized", ignoreCase = true)
                        isLoading.value = false
                    }
                }
            }
        }
    }
    fun addProductWithDefaults(product: ProdukResponse) {
        if (selectedProducts.value.none { it.id == product.id }) {
            selectedProducts.value = selectedProducts.value + CreateHilangBarangProductRequest(product.id, 0, product.hargaMinimum)
        }
    }
}
