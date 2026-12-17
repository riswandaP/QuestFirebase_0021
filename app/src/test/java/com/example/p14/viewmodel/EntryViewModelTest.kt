package com.example.p14.viewmodel

import com.example.p14.modeldata.DetailSiswa
import com.example.p14.modeldata.Siswa
import com.example.p14.repositori.RepositorySiswa
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

private class FakeRepositorySiswa : RepositorySiswa {
    val data = mutableListOf<Siswa>()

    override suspend fun getDataSiswa(): List<Siswa> = data.toList()
    override suspend fun getSatuSiswa(id: Long): Siswa? = data.firstOrNull { it.id == id }
    override suspend fun postDataSiswa(siswa: Siswa) {
        data.add(siswa)
    }

    override suspend fun editSatuSiswa(siswa: Siswa) {
        val index = data.indexOfFirst { it.id == siswa.id }
        if (index >= 0) data[index] = siswa
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        data.removeAll { it.id == id }
    }
}

class EntryViewModelTest {
    private val repo = FakeRepositorySiswa()
    private val viewModel = EntryViewModel(repo)

    @Test
    fun inputKosong_tidakValid() {
        viewModel.updateUiState(DetailSiswa(nama = "", alamat = "", telpon = ""))
        assertFalse(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun salahSatuKolomKosong_tidakValid() {
        viewModel.updateUiState(DetailSiswa(nama = "Wanda", alamat = "Bandung", telpon = ""))
        assertFalse(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun inputLengkap_valid() {
        viewModel.updateUiState(DetailSiswa(nama = "Wanda", alamat = "Bandung", telpon = "0812"))
        assertTrue(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun addSiswa_menyimpanDataKeRepository() = runBlocking {
        viewModel.updateUiState(DetailSiswa(nama = "Wanda", alamat = "Bandung", telpon = "0812"))
        assertTrue(viewModel.addSiswa())
        assertEquals(1, repo.data.size)
        assertEquals("Wanda", repo.data.first().nama)
    }

    @Test
    fun addSiswa_inputTidakValid_tidakMenyimpan() = runBlocking {
        viewModel.updateUiState(DetailSiswa(nama = "Wanda"))
        assertFalse(viewModel.addSiswa())
        assertTrue(repo.data.isEmpty())
    }
}
