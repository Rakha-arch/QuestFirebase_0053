package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.DetailSiswa
import com.example.myfirebase.modeldata.UIStateSiswa
import com.example.myfirebase.modeldata.toDataSiswa
import com.example.myfirebase.modeldata.toDetailSiswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.launch

class EditViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    /* Fungsi untuk mengambil data yang akan di-edit */
    fun getSiswa(id: Long) {
        viewModelScope.launch {
            val siswa = repositorySiswa.getDataSiswa().firstOrNull { it.id == id }
            if (siswa != null) {
                updateUiState(siswa.toDetailSiswa())
            }
        }
    }

    /* Fungsi untuk menyimpan hasil edit data siswa */
    suspend fun updateSiswa(): Boolean {
        if (!validasiInput()) return false
        return try {
            repositorySiswa.updateDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
            pesanError = null
            true
        } catch (e: Exception) {
            pesanError = "Gagal menyimpan ke Firestore. Periksa koneksi atau aturan akses database."
            false
        }
    }
}
