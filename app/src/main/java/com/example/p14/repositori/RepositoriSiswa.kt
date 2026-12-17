package com.example.p14.repositori

import com.example.p14.modeldata.Siswa
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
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

    override suspend fun getDataSiswa(): List<Siswa> =
        collection.get().await().documents
            .map { it.toSiswa() }
            .sortedBy { it.nama.lowercase() }

    override suspend fun postDataSiswa(siswa: Siswa) {
        // ID dibuat sendiri (timestamp) dan dipakai juga sebagai ID dokumen,
        // sehingga edit/hapus selalu menunjuk dokumen yang sama.
        val idBaru = if (siswa.id == 0L) System.currentTimeMillis() else siswa.id
        collection.document(idBaru.toString()).set(siswa.toMap(idBaru)).await()
    }
}
