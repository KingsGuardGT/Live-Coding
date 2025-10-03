package com.seucom.minierp.core.data.source.remote.api

import com.google.gson.annotations.SerializedName

// Gudang (Warehouse)
data class GudangResponse(
    @SerializedName("id") val id: String,
    @SerializedName("nama") val nama: String
)
data class GudangListResponse(
    @SerializedName("data") val data: List<GudangResponse>
)

// Produk (Product)
data class ProdukResponse(
    @SerializedName("id") val id: String,
    @SerializedName("kode") val kode: String,
    @SerializedName("nama") val nama: String,
    @SerializedName("harga_default") val hargaDefault: Double,
    @SerializedName("harga_minimum") val hargaMinimum: Double,
    @SerializedName("harga_maksimum") val hargaMaksimum: Double
)
data class ProdukListResponse(
    @SerializedName("data") val data: List<ProdukResponse>
)

// Hilang Barang List
data class HilangBarangListItemResponse(
    @SerializedName("id") val id: String,
    @SerializedName("tanggal") val tanggal: String,
    @SerializedName("gudang") val gudang: String,
    @SerializedName("total_biaya") val totalBiaya: Double,
    @SerializedName("catatan") val catatan: String?
)
data class HilangBarangListResponse(
    @SerializedName("data") val data: List<HilangBarangListItemResponse>
)

// Hilang Barang Detail
data class HilangBarangDetailProductResponse(
    @SerializedName("id") val id: String,
    @SerializedName("kode") val kode: String,
    @SerializedName("nama") val nama: String,
    @SerializedName("qty") val qty: Int,
    @SerializedName("biaya") val biaya: Double
)
data class HilangBarangDetailResponse(
    @SerializedName("id") val id: String,
    @SerializedName("tanggal") val tanggal: String,
    @SerializedName("gudang") val gudang: String,
    @SerializedName("total_biaya") val totalBiaya: Double,
    @SerializedName("catatan") val catatan: String?,
    @SerializedName("produk") val produk: List<HilangBarangDetailProductResponse>
)

// Create Hilang Barang Request/Response
data class CreateHilangBarangProductRequest(
    @SerializedName("id") val id: String,
    @SerializedName("qty") val qty: Int,
    @SerializedName("biaya") val biaya: Double
)
data class CreateHilangBarangRequest(
    @SerializedName("tanggal") val tanggal: String,
    @SerializedName("gudang_id") val gudangId: String,
    @SerializedName("catatan") val catatan: String?,
    @SerializedName("produk") val produk: List<CreateHilangBarangProductRequest>
)
data class CreateHilangBarangResponse(
    @SerializedName("id") val id: String
)

