package com.seucom.minierp.core.data.repository

import com.seucom.minierp.core.data.source.remote.response.HilangBarangTransaction

interface HilangBarangRepository {
    fun getAllTransactions(): List<HilangBarangTransaction>
    fun getTransactionById(id: String): HilangBarangTransaction?
    fun addTransaction(transaction: HilangBarangTransaction)
}

class HilangBarangRepositoryImpl : HilangBarangRepository {
    private val transactions = mutableListOf<HilangBarangTransaction>()

    override fun getAllTransactions(): List<HilangBarangTransaction> = transactions

    override fun getTransactionById(id: String): HilangBarangTransaction? =
        transactions.find { it.id == id }

    override fun addTransaction(transaction: HilangBarangTransaction) {
        transactions.add(transaction)
    }
}

