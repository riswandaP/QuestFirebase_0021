package com.example.p14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.p14.modeldata.Siswa
import com.example.p14.repositori.RepositorySiswa
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<Siswa> = listOf()) : StatusUiSiswa
    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}

class HomeViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var statusUiSiswa: StatusUiSiswa by mutableStateOf(StatusUiSiswa.Loading)
        private set

    /** Dipanggil saat halaman tampil (onResume) dan saat tombol "Coba Lagi" ditekan. */
    fun loadSiswa() {
        viewModelScope.launch {
            // Jangan tampilkan loading lagi bila daftar sudah ada (hindari kedip saat kembali).
            if (statusUiSiswa !is StatusUiSiswa.Success) {
                statusUiSiswa = StatusUiSiswa.Loading
            }
            statusUiSiswa = try {
                StatusUiSiswa.Success(repositorySiswa.getDataSiswa())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                StatusUiSiswa.Error
            }
        }
    }
}
