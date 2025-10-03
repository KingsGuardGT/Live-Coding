package com.seucom.minierp.ui.screen.hilangBarang

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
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

@Composable
fun HilangBarangListScreen(
    viewModel: HilangBarangListViewModel,
    onTransactionClick: (String) -> Unit,
    onBack: (() -> Unit)? = null // Optional back action
) {
    val transactions by viewModel.transactions.collectAsState()
    val selectedDate by viewModel.selectedDate.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    var showCreateScreen by remember { mutableStateOf(false) }
    val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale.forLanguageTag("id"))
    val cardHeaderFormat = SimpleDateFormat("dd MMM yy", Locale.forLanguageTag("id"))

    val context = LocalContext.current

    // Always check this first!
    if (showCreateScreen) {
        HilangBarangCreateScreen(
            viewModel = remember { HilangBarangCreateViewModel(viewModel.repository) },
            onBack = { showCreateScreen = false },
            onTransactionCreated = {
                showCreateScreen = false
                viewModel.fetchTransactions()
            },
            onSessionExpired = {
                showCreateScreen = false
                // Optionally, you can trigger a global session expired handler here if needed
            }
        )
        return
    }

    fun formatDisplayDate(dateStr: String): String {
        return try {
            val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateStr)
            parsed?.let { cardHeaderFormat.format(it).uppercase(Locale.forLanguageTag("id")) } ?: dateStr
        } catch (_: Exception) { dateStr }
    }

    fun formatCurrency(amount: Number): String {
        return "Rp. " + amount.toLong().toString().reversed().chunked(3).joinToString(".").reversed()
    }

    LaunchedEffect(selectedDate) {
        viewModel.fetchTransactions()
    }

    Column(Modifier.fillMaxSize().background(Color(0xFFF7F7F7))) {
        // Header
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(vertical = 18.dp, horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterVertically)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Spacer(Modifier.width(8.dp))
            }
            Text(
                "Hilang Barang",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
        // Filter Section
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Filter by tanggal", fontWeight = FontWeight.Medium)
            Spacer(Modifier.width(8.dp))
            val calendar = Calendar.getInstance()
            val showDatePicker = remember { mutableStateOf(false) }
            Button(
                onClick = { showDatePicker.value = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF1F1F1)),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(Icons.Default.DateRange, contentDescription = "Pilih Tanggal", tint = Color.Gray)
                Spacer(Modifier.width(6.dp))
                Text(selectedDate?.let { dateFormat.format(it) } ?: "Pilih Tanggal", color = Color.Black)
            }
            if (showDatePicker.value) {
                val date = selectedDate ?: calendar.time
                val cal = Calendar.getInstance().apply { time = date }
                DatePickerDialog(
                    context,
                    { _, year, month, dayOfMonth ->
                        val newCal = Calendar.getInstance().apply { set(year, month, dayOfMonth) }
                        viewModel.setDate(newCal.time)
                        showDatePicker.value = false
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
                ).show()
            }
        }
        // Transaction List or Empty State
        if (transactions.isEmpty()) {
            Column(
                Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Optional: Add illustration here
                Text("Tidak ada transaksi pada tanggal ini.", color = Color.Gray, fontSize = 16.sp)
            }
        } else {
            LazyColumn(Modifier.weight(1f)) {
                items(transactions) { trx ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .clickable { onTransactionClick(trx.id) },
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                formatDisplayDate(trx.tanggal),
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = Color(0xFF388E3C)
                            )
                            Spacer(Modifier.height(2.dp))
                            Text("Gudang: ${trx.gudang}", fontSize = 14.sp)
                            Text(
                                "Total Biaya: ${formatCurrency(trx.totalBiaya)}",
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF388E3C),
                                fontSize = 14.sp
                            )
                            trx.catatan?.let {
                                Spacer(Modifier.height(2.dp))
                                Text("Catatan: $it", fontSize = 13.sp, color = Color.DarkGray, maxLines = 1)
                            }
                        }
                    }
                }
            }
        }
        // Floating Add Button
        Box(Modifier.fillMaxWidth().padding(16.dp)) {
            FloatingActionButton(
                onClick = { showCreateScreen = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.align(Alignment.BottomEnd)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Transaksi")
            }
        }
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
}
