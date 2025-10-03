package com.seucom.minierp.core.domain.hilangbarang

import com.seucom.minierp.core.data.repository.HilangBarangRepository
import com.seucom.minierp.core.data.source.remote.response.HilangBarangTransaction

class GetHilangBarangTransactions(private val repository: HilangBarangRepository) {
    operator fun invoke(): List<HilangBarangTransaction> = repository.getAllTransactions()
}

class GetHilangBarangTransactionById(private val repository: HilangBarangRepository) {
    operator fun invoke(id: String): HilangBarangTransaction? = repository.getTransactionById(id)
}

class CreateHilangBarangTransaction(private val repository: HilangBarangRepository) {
    fun validate(transaction: HilangBarangTransaction): Boolean {
        if (transaction.warehouseId.isBlank() || transaction.warehouseName.isBlank()) return false
        val productIds = mutableSetOf<String>()
        for (item in transaction.items) {
            if (item.productId.isBlank() || item.productName.isBlank()) return false
            if (item.qty <= 0) return false
            if (item.cost < 0) return false
            if (!productIds.add(item.productId)) return false // duplicate
        }
        return true
    }
    operator fun invoke(transaction: HilangBarangTransaction): Boolean {
        if (!validate(transaction)) return false
        repository.addTransaction(transaction)
        return true
    }
}

