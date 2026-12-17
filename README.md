# QuestFirebase_0021

Aplikasi Android **CRUD Data Siswa** menggunakan **Jetpack Compose**, arsitektur **MVVM**, dan **Cloud Firestore (Firebase)** sebagai basis data online.

| | |
|---|---|
| Nama | _Muhammad Riswanda Putra Nugraha_ |
| NIM | _20240140021_ |
| Mata kuliah | Pemrograman Aplikasi Mobile (PAM) |
| Package | `com.example.p14` |
| Firebase project | `p14pam` |

## Fitur

- **Lihat daftar** siswa dari Firestore (status Loading, Success, dan Error dengan tombol *Coba Lagi*).
- **Tambah** siswa (validasi: nama, alamat, dan telepon wajib diisi).
- **Detail** siswa.
- **Edit** siswa.
- **Hapus** siswa dengan dialog konfirmasi.

## Teknologi

- Kotlin, Jetpack Compose (Material 3)
- Navigation Compose, ViewModel + `SavedStateHandle`
- Firebase BOM, Cloud Firestore, `kotlinx-coroutines-play-services` (`await()`)
- Gradle Version Catalog (`gradle/libs.versions.toml`)

## Struktur proyek

```
app/src/main/java/com/example/p14/
├── MainActivity.kt
├── modeldata/Siswa.kt                 # Siswa, DetailSiswa, UIStateSiswa
├── repositori/
│   ├── RepositoriSiswa.kt             # interface + FirebaseRepositorySiswa
│   └── ContainerApp.kt                # DI manual + AplikasiDataSiswa (Application)
├── viewmodel/
│   ├── HomeViewModel.kt
│   ├── EntryViewModel.kt
│   ├── DetailViewModel.kt
│   ├── EditViewModel.kt
│   └── PenyediaViewModel.kt           # ViewModel factory
└── view/
    ├── HalamanHome.kt / HalamanEntry.kt / HalamanDetail.kt / HalamanEdit.kt
    ├── SiswaTopAppBar.kt
    ├── route/                         # DestinasiNavigasi, Home, Entry, Detail, Edit
    └── controllNavigasi/PetaNavigasi.kt
```

## Struktur data Firestore

Koleksi `siswa`, ID dokumen = nilai field `id`:

| Field | Tipe | Keterangan |
|---|---|---|
| `id` | number | ID unik (timestamp saat dibuat), sama dengan ID dokumen |
| `nama` | string | |
| `alamat` | string | |
| `telpon` | string | |

## Cara menjalankan

1. Buka proyek di Android Studio, lalu **Sync Project with Gradle Files**.
2. Di [Firebase Console](https://console.firebase.google.com) buka proyek `p14pam`, lalu buat **Firestore Database**.
3. Pastikan aturan (*rules*) mengizinkan akses selama pengembangan:
   ```
   rules_version = '2';
   service cloud.firestore {
     match /databases/{database}/documents {
       match /siswa/{doc} {
         allow read, write: if true;
       }
     }
   }
   ```
   Aturan ini hanya untuk latihan, jangan dipakai di aplikasi sungguhan.
4. Pastikan `app/google-services.json` memakai `package_name` `com.example.p14`.
5. Jalankan di emulator atau perangkat yang terhubung internet.

## Screenshot hasil running dan operasi

> Semua gambar disimpan di folder [`docs/screenshots`](docs/screenshots).

### 1. Firebase Console

| Firestore sebelum ada data | Firestore setelah tambah data |
|---|---|
| ![Firestore awal](docs/screenshots/01-firestore-awal.png) | ![Firestore setelah tambah](docs/screenshots/06-firestore-setelah-tambah.png) |

### 2. Halaman Home (daftar siswa)

| Home kosong | Home setelah ada data |
|---|---|
| ![Home kosong](docs/screenshots/02-home-kosong.png) | ![Home berisi](docs/screenshots/05-home-setelah-tambah.png) |

### 3. Operasi Tambah (Create)

| Form kosong (tombol nonaktif) | Form terisi |
|---|---|
| ![Entry kosong](docs/screenshots/03-entry-kosong.png) | ![Entry terisi](docs/screenshots/04-entry-terisi.png) |

### 4. Halaman Detail (Read)

![Detail](docs/screenshots/07-detail.png)

### 5. Operasi Edit (Update)

| Form edit (data lama) | Setelah diubah |
|---|---|
| ![Edit](docs/screenshots/08-edit-form.png) | ![Detail setelah edit](docs/screenshots/09-detail-setelah-edit.png) |

![Firestore setelah edit](docs/screenshots/10-firestore-setelah-edit.png)

### 6. Operasi Hapus (Delete)

| Dialog konfirmasi | Home setelah hapus |
|---|---|
| ![Dialog hapus](docs/screenshots/11-dialog-hapus.png) | ![Home setelah hapus](docs/screenshots/12-home-setelah-hapus.png) |

![Firestore setelah hapus](docs/screenshots/13-firestore-setelah-hapus.png)

### 7. Kondisi gagal memuat (opsional)

![Error](docs/screenshots/14-error-coba-lagi.png)

## Catatan

- Daftar dimuat ulang otomatis setiap halaman Home dan Detail kembali tampil, sehingga hasil tambah, edit, dan hapus langsung terlihat.
- Unit test: `./gradlew test` (validasi input dan penyimpanan pada `EntryViewModel`).
