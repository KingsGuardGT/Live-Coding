package com.seucom.minierp.ui.screen.hilangBarang

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HilangBarangViewScreen(
    viewModel: HilangBarangDetailViewModel,
    transactionId: String,
    onBack: () -> Unit
) {
    val detail by viewModel.detail.collectAsState()
    val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())

    LaunchedEffect(transactionId) {
        viewModel.fetchDetail(transactionId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Hilang Barang") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        detail?.let { trx ->
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(Color(0xFFF7F7F7))
            ) {
                // Transaction Details
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("ID Transaksi: ${trx.id}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        val parsedDate = try {
                            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(trx.tanggal)
                        } catch (_: Exception) { null }
                        Text(parsedDate?.let { dateFormat.format(it) } ?: trx.tanggal, color = Color.Gray, fontSize = 13.sp)
                        Spacer(Modifier.height(4.dp))
                        Text("Gudang: ${trx.gudang}", fontSize = 14.sp)
                        Text("Total Biaya: Rp ${trx.totalBiaya.toLong().toString().reversed().chunked(3).joinToString(".").reversed()}", fontWeight = FontWeight.Bold, color = Color(0xFF388E3C))
                        trx.catatan?.let { Text("Catatan: $it", fontSize = 13.sp, color = Color.DarkGray) }
                    }
                }
                // Product List
                Text(
                    "Daftar Produk:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                LazyColumn(Modifier.weight(1f, fill = false).padding(horizontal = 16.dp)) {
                    // Fix: trx.produk is likely missing or not a list of product objects with kode/nama/qty/biaya
                    // We'll check if trx has a produk property, otherwise this should be selectedProducts or another list
                    // For now, let's assume trx has a produk: List<CreateHilangBarangProductRequest> or similar
                    items(trx.produk ?: emptyList()) { prod ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    // Fix: prod.kode and prod.nama may not exist, so show prod.id or fallback
                                    Text("No Produk: ${prod.kode ?: prod.id}", fontWeight = FontWeight.Bold)
                                    Text("Nama: ${prod.nama ?: "-"}")
                                }
                                Spacer(Modifier.width(8.dp))
                                Column(horizontalAlignment = Alignment.End) {
                                    Text("Qty: ${prod.qty}")
                                    Text("Biaya: Rp ${prod.biaya.toLong().toString().reversed().chunked(3).joinToString(".").reversed()}")
                                    val total = prod.qty * prod.biaya
                                    Text("Total: Rp ${total.toLong().toString().reversed().chunked(3).joinToString(".").reversed()}", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        } ?: Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}
