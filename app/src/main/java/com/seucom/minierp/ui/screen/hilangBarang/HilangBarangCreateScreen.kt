package com.seucom.minierp.ui.screen.hilangBarang

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HilangBarangCreateScreen(
    viewModel: HilangBarangCreateViewModel,
    onBack: () -> Unit,
    onTransactionCreated: () -> Unit,
    onSessionExpired: () -> Unit
) {
    val produkList by viewModel.produkList.collectAsState()
    val selectedGudang by viewModel.selectedGudang.collectAsState()
    val selectedDate by viewModel.selectedDate.collectAsState()
    val catatan by viewModel.catatan.collectAsState()
    val selectedProducts by viewModel.selectedProducts.collectAsState()
    val isSaving by viewModel.isSaving.collectAsState()
    val saveSuccess by viewModel.saveSuccess.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val sessionExpired by viewModel.sessionExpired.collectAsState()
    var showProductPicker by remember { mutableStateOf(false) }
    var showExitConfirm by remember { mutableStateOf(false) }
    val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
    val context = LocalContext.current

    // Confirmation dialog on exit
    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text("Konfirmasi") },
            text = { Text("Apakah Anda yakin ingin keluar? Perubahan belum disimpan.") },
            confirmButton = {
                TextButton(onClick = { showExitConfirm = false; onBack() }) { Text("Ya, Keluar") }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) { Text("Batal") }
            }
        )
    }

    // Success dialog
    if (saveSuccess == true) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Sukses") },
            text = { Text("Transaksi berhasil disimpan.") },
            confirmButton = {
                TextButton(onClick = onTransactionCreated) { Text("OK") }
            },
            dismissButton = {}
        )
    }

    if (sessionExpired) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Sesi Habis") },
            text = { Text("Sesi Anda telah habis, silakan login kembali.") },
            confirmButton = {
                TextButton(onClick = onSessionExpired) { Text("OK") }
            },
            dismissButton = {}
        )
        return
    }

    LaunchedEffect(Unit) {
        viewModel.fetchGudangList()
        viewModel.fetchProdukList()
    }

    if (isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }
    if (errorMessage != null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(errorMessage ?: "Terjadi kesalahan.", color = Color.Red)
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Buat Transaksi") },
                navigationIcon = {
                    IconButton(onClick = { showExitConfirm = true }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        bottomBar = {
            Button(
                onClick = { viewModel.saveTransaction() },
                enabled = !isSaving && selectedGudang != null && selectedProducts.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Simpan")
            }
        }
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF7F7F7))
        ) {
            // Form Fields
            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Tanggal:", modifier = Modifier.width(80.dp))
                val showDatePicker = remember { mutableStateOf(false) }
                Button(onClick = { showDatePicker.value = true }) {
                    Text(dateFormat.format(selectedDate))
                }
                if (showDatePicker.value) {
                    // Use Android DatePickerDialog
                    val cal = Calendar.getInstance().apply { time = selectedDate }
                    DatePickerDialog(
                        context,
                        { _, year, month, dayOfMonth ->
                            val newCal = Calendar.getInstance().apply { set(year, month, dayOfMonth) }
                            viewModel.selectedDate.value = newCal.time
                            showDatePicker.value = false
                        },
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                    ).show()
                }
            }
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            }
            OutlinedTextField(
                value = catatan,
                onValueChange = { viewModel.catatan.value = it },
                label = { Text("Catatan") },
                placeholder = { Text("Tuliskan catatan tambahan…") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                maxLines = 3
            )
            // Products Section
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Produk", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { showProductPicker = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Produk")
                }
            }
            // Product Picker Modal
            if (showProductPicker) {
                AlertDialog(
                    onDismissRequest = { showProductPicker = false },
                    title = { Text("Pilih Produk") },
                    text = {
                        LazyColumn(Modifier.heightIn(max = 300.dp)) {
                            items(produkList) { produk ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable {
                                            // Add product with default Qty = 0, Biaya = hargaMinimum
                                            viewModel.addProductWithDefaults(produk)
                                            showProductPicker = false
                                        },
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                                ) {
                                    Column(Modifier.padding(12.dp)) {
                                        Text("No Produk: ${produk.kode}", fontWeight = FontWeight.Bold)
                                        Text("Nama: ${produk.nama}")
                                        Text("Harga Default: Rp ${produk.hargaDefault.toLong().toString().reversed().chunked(3).joinToString(".").reversed()}", color = Color(0xFF388E3C))
                                        Text("Harga Min: Rp ${produk.hargaMinimum.toLong().toString().reversed().chunked(3).joinToString(".").reversed()}", color = Color(0xFF1976D2))
                                        Text("Harga Maks: Rp ${produk.hargaMaksimum.toLong().toString().reversed().chunked(3).joinToString(".").reversed()}", color = Color(0xFFD32F2F))
                                    }
                                }
                            }
                        }
                    },
                    confirmButton = {},
                    dismissButton = {
                        TextButton(onClick = { showProductPicker = false }) { Text("Tutup") }
                    }
                )
            }
            // Selected Products List
            LazyColumn(Modifier.weight(1f, fill = false).padding(horizontal = 16.dp)) {
                items(selectedProducts) { prod ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                val produk = produkList.find { it.id == prod.id }
                                Text("No Produk: ${produk?.kode ?: prod.id}", fontWeight = FontWeight.Bold)
                                Text("Nama: ${produk?.nama ?: "-"}")
                            }
                            Spacer(Modifier.width(8.dp))
                            Column(horizontalAlignment = Alignment.End) {
                                var qty by remember { mutableIntStateOf(prod.qty) }
                                var biaya by remember { mutableDoubleStateOf(prod.biaya) }
                                OutlinedTextField(
                                    value = qty.toString(),
                                    onValueChange = {
                                        qty = it.toIntOrNull() ?: 0
                                        viewModel.updateProductQtyAndBiaya(prod.id, qty, biaya)
                                    },
                                    label = { Text("Qty") },
                                    modifier = Modifier.width(60.dp)
                                )
                                OutlinedTextField(
                                    value = biaya.toString(),
                                    onValueChange = {
                                        biaya = it.toDoubleOrNull() ?: 0.0
                                        viewModel.updateProductQtyAndBiaya(prod.id, qty, biaya)
                                    },
                                    label = { Text("Biaya") },
                                    modifier = Modifier.width(100.dp)
                                )
                                TextButton(onClick = { viewModel.removeProduct(prod.id) }) {
                                    Text("Hapus", color = Color.Red)
                                }
                            }
                        }
                    }
                }
            }
            // Summary Section
            val total = selectedProducts.sumOf { it.qty * it.biaya }
            Text(
                "TOTAL = Rp ${total.toLong().toString().reversed().chunked(3).joinToString(".").reversed()}",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF388E3C),
                modifier = Modifier.align(Alignment.End).padding(16.dp)
            )
        }
    }
}
