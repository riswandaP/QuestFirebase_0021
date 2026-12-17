package com.example.p14.repositori

import com.example.p14.modeldata.Siswa
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun editSatuSiswa(siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    private fun DocumentSnapshot.toSiswa(): Siswa = Siswa(
        id = getLong("id") ?: id.toLongOrNull() ?: 0L,
        nama = getString("nama") ?: "",
        alamat = getString("alamat") ?: "",
        telpon = getString("telpon") ?: ""
    )

    private fun Siswa.toMap(idSiswa: Long): Map<String, Any> = hashMapOf(
        "id" to idSiswa,
        "nama" to nama,
        "alamat" to alamat,
        "telpon" to telpon
    )

    /**
     * Mencari dokumen berdasarkan ID dokumen. Jika tidak ada, dicari berdasarkan
     * field "id" (untuk data lama yang dibuat dengan ID dokumen acak).
     */
    private suspend fun cariDokumen(id: Long): DocumentSnapshot? {
        val langsung = collection.document(id.toString()).get().await()
        if (langsung.exists()) return langsung
        return collection.whereEqualTo("id", id).limit(1).get().await().documents.firstOrNull()
    }

    override suspend fun getDataSiswa(): List<Siswa> =
        collection.get().await().documents
            .map { it.toSiswa() }
            .sortedBy { it.nama.lowercase() }

    override suspend fun getSatuSiswa(id: Long): Siswa? = cariDokumen(id)?.toSiswa()

    override suspend fun postDataSiswa(siswa: Siswa) {
        // ID dibuat sendiri (timestamp) dan dipakai juga sebagai ID dokumen,
        // sehingga edit/hapus selalu menunjuk dokumen yang sama.
        val idBaru = if (siswa.id == 0L) System.currentTimeMillis() else siswa.id
        collection.document(idBaru.toString()).set(siswa.toMap(idBaru)).await()
    }

    override suspend fun editSatuSiswa(siswa: Siswa) {
        val ref: DocumentReference =
            cariDokumen(siswa.id)?.reference ?: collection.document(siswa.id.toString())
        ref.set(siswa.toMap(siswa.id)).await()
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        val ref: DocumentReference =
            cariDokumen(id)?.reference ?: collection.document(id.toString())
        ref.delete().await()
    }
}
