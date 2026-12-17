package com.example.p14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.p14.modeldata.Siswa
import com.example.p14.repositori.RepositorySiswa
import com.example.p14.view.route.DestinasiDetail
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface StatusUiDetail {
    data class Success(val siswa: Siswa) : StatusUiDetail
    object NotFound : StatusUiDetail
    object Error : StatusUiDetail
    object Loading : StatusUiDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val idSiswa: Long = checkNotNull(savedStateHandle.get<Long>(DestinasiDetail.itemIdArg))

    var statusUiDetail: StatusUiDetail by mutableStateOf(StatusUiDetail.Loading)
        private set

    fun loadSiswa() {
        viewModelScope.launch {
            if (statusUiDetail !is StatusUiDetail.Success) {
                statusUiDetail = StatusUiDetail.Loading
            }
            statusUiDetail = try {
                val siswa = repositorySiswa.getSatuSiswa(idSiswa)
                if (siswa != null) StatusUiDetail.Success(siswa) else StatusUiDetail.NotFound
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                StatusUiDetail.Error
            }
        }
    }

    /** Mengembalikan true bila data berhasil dihapus. */
    suspend fun hapusSiswa(): Boolean {
        return try {
            repositorySiswa.hapusSatuSiswa(idSiswa)
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            false
        }
    }
}
