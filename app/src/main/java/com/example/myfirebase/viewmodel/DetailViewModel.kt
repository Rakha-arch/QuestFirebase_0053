package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.Siswa
import com.example.myfirebase.modeldata.DetailSiswa
import com.example.myfirebase.modeldata.toDataSiswa
import com.example.myfirebase.modeldata.toDetailSiswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface DetailUiState {
    data class Success(val detailSiswa: DetailSiswa = DetailSiswa()) : DetailUiState
    object Error : DetailUiState
    object Loading : DetailUiState
}

sealed interface StatusUIDetail {
    data class Success(val satusiswa: Siswa?) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var detailUiState: DetailUiState by mutableStateOf(DetailUiState.Loading)
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    fun getSiswa(id: Long) {
        viewModelScope.launch {
            detailUiState = DetailUiState.Loading
            detailUiState = try {
                val siswa = repositorySiswa.getDataSiswa().firstOrNull { it.id == id }
                if (siswa != null) {
                    DetailUiState.Success(siswa.toDetailSiswa())
                } else {
                    DetailUiState.Error
                }
            } catch (e: IOException) {
                DetailUiState.Error
            } catch (e: Exception) {
                DetailUiState.Error
            }
        }
    }

    /* Fungsi untuk menghapus data siswa */
    suspend fun deleteSiswa(): Boolean {
        val state = detailUiState
        if (state !is DetailUiState.Success) return false
        return try {
            repositorySiswa.deleteDataSiswa(state.detailSiswa.toDataSiswa())
            pesanError = null
            true
        } catch (e: Exception) {
            pesanError = "Gagal menghapus data. Periksa koneksi atau aturan akses database."
            false
        }
    }
}
