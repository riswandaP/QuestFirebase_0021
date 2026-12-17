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

### 1. Firebase Console
DATA SISWA KOSONG:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 202459" src="https://github.com/user-attachments/assets/4d222753-72fc-4882-ad78-0d5ff889e496" />
DATA SISWA TERISI:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 203159" src="https://github.com/user-attachments/assets/40d68a31-072c-40a1-bb77-62c7db870f05" />


### 2. Halaman Home (daftar siswa)
HOME KOSONG:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 202935" src="https://github.com/user-attachments/assets/bfe4437a-4e9e-4d24-93c1-39ff67949fb0" />
HOME TERISI:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 203112" src="https://github.com/user-attachments/assets/9c66c9fd-0149-46ca-bd79-b8fab12dab3b" />


### 3. Operasi Tambah (Create)
FORM BELUM TERISI
<img width="1919" height="1079" alt="Screenshot 2026-12-17 202959" src="https://github.com/user-attachments/assets/5b2ef97a-5983-49d3-9394-c19b38882d97" />
FORM SUDAH TERISI
<img width="1919" height="1079" alt="Screenshot 2026-12-17 203040" src="https://github.com/user-attachments/assets/a7e92073-c286-4ca8-bbf4-909b126c6ff5" />

### 4. Halaman Detail (Read)

<img width="1918" height="1079" alt="Screenshot 2026-12-17 203233" src="https://github.com/user-attachments/assets/c2fa4645-7cce-44d5-9508-7c7dce3bacee" />

### 5. Operasi Edit (Update)
FORM EDIT DATA LAMA:
<img width="1918" height="1079" alt="Screenshot 2026-12-17 203314" src="https://github.com/user-attachments/assets/985a9981-dd30-40ac-85b9-6503ce62ca60" />
DATA BARU:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 203412" src="https://github.com/user-attachments/assets/0388913b-bd4b-45c7-8f6e-366d4d66096f" />

FIRESTORE SETELAH DATA BARU:
<img width="1917" height="1079" alt="Screenshot 2026-12-17 203426" src="https://github.com/user-attachments/assets/4306e327-8a13-403b-aa4e-4572913771a8" />


### 6. Operasi Hapus (Delete)
DIALOG KONFIRMASI:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 203514" src="https://github.com/user-attachments/assets/9846fdae-eaaa-4b59-add6-9b4e0bc3ffd3" />
HALAMAN SETELAH HAPUS:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 203526" src="https://github.com/user-attachments/assets/7c1c46cb-520e-4826-af4e-bf8df47ab83f" />

FIRESTORE SETELAH DI HAPUS:
<img width="1919" height="1079" alt="Screenshot 2026-12-17 203622" src="https://github.com/user-attachments/assets/ca929bb0-6c78-4c16-9ae0-1efeee6795d5" />

## Catatan

- Daftar dimuat ulang otomatis setiap halaman Home dan Detail kembali tampil, sehingga hasil tambah, edit, dan hapus langsung terlihat.
- Unit test: `./gradlew test` (validasi input dan penyimpanan pada `EntryViewModel`).
