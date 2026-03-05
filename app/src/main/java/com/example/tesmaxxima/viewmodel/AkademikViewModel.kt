package com.example.tesmaxxima.viewmodel


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tesmaxxima.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AkademikViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = AkademikRepository(application)

    private val _siswaList = MutableStateFlow<List<Siswa>>(emptyList())
    val siswaList: StateFlow<List<Siswa>> = _siswaList

    private val _matpelList = MutableStateFlow<List<MataPelajaran>>(emptyList())
    val matpelList: StateFlow<List<MataPelajaran>> = _matpelList

    private val _ujianList = MutableStateFlow<List<Ujian>>(emptyList())
    val ujianList: StateFlow<List<Ujian>> = _ujianList

    private val _pesertaList = MutableStateFlow<List<Peserta>>(emptyList())
    val pesertaList: StateFlow<List<Peserta>> = _pesertaList

    private val _ujianDetail = MutableStateFlow<List<UjianDetail>>(emptyList())
    val ujianDetail: StateFlow<List<UjianDetail>> = _ujianDetail

    private val _siswaLulus = MutableStateFlow<List<SiswaLulus>>(emptyList())
    val siswaLulus: StateFlow<List<SiswaLulus>> = _siswaLulus

    private val _siswaTidakLulus = MutableStateFlow<List<SiswaTidakLulus>>(emptyList())
    val siswaTidakLulus: StateFlow<List<SiswaTidakLulus>> = _siswaTidakLulus

    private val _ujianByTanggal = MutableStateFlow<List<Ujian>>(emptyList())
    val ujianByTanggal: StateFlow<List<Ujian>> = _ujianByTanggal

    init { loadAll() }

    fun loadAll() {
        viewModelScope.launch(Dispatchers.IO) {
            _siswaList.value = repo.getAllSiswa()
            _matpelList.value = repo.getAllMatpel()
            _ujianList.value = repo.getAllUjian()
            _pesertaList.value = repo.getAllPeserta()
            _ujianDetail.value = repo.getUjianDetail()
            _siswaLulus.value = repo.getSiswaLulus()
            _siswaTidakLulus.value = repo.getSiswaTidakLulus()
        }
    }

    fun addSiswa(s: Siswa) = viewModelScope.launch(Dispatchers.IO) { repo.insertSiswa(s); loadAll() }
    fun editSiswa(s: Siswa) = viewModelScope.launch(Dispatchers.IO) { repo.updateSiswa(s); loadAll() }
    fun removeSiswa(nis: String) = viewModelScope.launch(Dispatchers.IO) { repo.deleteSiswa(nis); loadAll() }

    fun addMatpel(m: MataPelajaran) = viewModelScope.launch(Dispatchers.IO) { repo.insertMatpel(m); loadAll() }
    fun editMatpel(m: MataPelajaran) = viewModelScope.launch(Dispatchers.IO) { repo.updateMatpel(m); loadAll() }
    fun removeMatpel(id: Int) = viewModelScope.launch(Dispatchers.IO) { repo.deleteMatpel(id); loadAll() }

    fun addUjian(u: Ujian) = viewModelScope.launch(Dispatchers.IO) { repo.insertUjian(u); loadAll() }
    fun editUjian(u: Ujian) = viewModelScope.launch(Dispatchers.IO) { repo.updateUjian(u); loadAll() }
    fun removeUjian(id: Int) = viewModelScope.launch(Dispatchers.IO) { repo.deleteUjian(id); loadAll() }

    fun addPeserta(p: Peserta) = viewModelScope.launch(Dispatchers.IO) { repo.insertPeserta(p); loadAll() }
    fun editPeserta(p: Peserta) = viewModelScope.launch(Dispatchers.IO) { repo.updatePeserta(p); loadAll() }
    fun removePeserta(id: Int) = viewModelScope.launch(Dispatchers.IO) { repo.deletePeserta(id); loadAll() }

    fun filterUjianByTanggal(tanggal: String) = viewModelScope.launch(Dispatchers.IO) {
        _ujianByTanggal.value = repo.getUjianByTanggal(tanggal)
    }
}