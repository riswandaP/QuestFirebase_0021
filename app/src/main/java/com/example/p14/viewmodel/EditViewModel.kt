package com.example.p14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.p14.modeldata.DetailSiswa
import com.example.p14.modeldata.UIStateSiswa
import com.example.p14.modeldata.toDataSiswa
import com.example.p14.modeldata.toUiStateSiswa
import com.example.p14.repositori.RepositorySiswa
import com.example.p14.view.route.DestinasiEdit
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val idSiswa: Long = checkNotNull(savedStateHandle.get<Long>(DestinasiEdit.itemIdArg))

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var dataDimuat by mutableStateOf(false)
        private set

    init {
        viewModelScope.launch {
            try {
                repositorySiswa.getSatuSiswa(idSiswa)?.let {
                    uiStateSiswa = it.toUiStateSiswa(isEntryValid = true)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // biarkan form kosong; pengguna dapat kembali
            }
            dataDimuat = true
        }
    }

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

    /** Mengembalikan true bila perubahan berhasil disimpan. */
    suspend fun editSiswa(): Boolean {
        if (!validasiInput() || uiStateSiswa.detailSiswa.id == 0L) return false
        return try {
            repositorySiswa.editSatuSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            false
        }
    }
}
