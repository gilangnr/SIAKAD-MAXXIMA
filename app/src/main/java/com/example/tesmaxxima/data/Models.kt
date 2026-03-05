package com.example.tesmaxxima.data

data class Siswa(
    val nis: String,
    val nama: String,
    val alamat: String
)

data class MataPelajaran(
    val idMatpel: Int = 0,
    val namaMatpel: String
)

data class Ujian(
    val idUjian: Int = 0,
    val namaUjian: String,
    val idMatpel: Int,
    val tanggal: String
)

data class Peserta(
    val idPeserta: Int = 0,
    val nis: String,
    val ujianId: Int,
    val nilai: Double = 0.0,
    val lulus: Boolean = false
)

data class UjianDetail(
    val namaUjian: String,
    val namaMatpel: String,
    val tanggal: String,
    val jumlahPeserta: Int
)

data class SiswaLulus(
    val nama: String,
    val nis: String,
    val jumlahLulus: Int
)

data class SiswaTidakLulus(
    val nama: String,
    val nis: String,
    val namaUjian: String,
    val namaMatpel: String,
    val nilai: Double
)