# MyFirebase — Data Siswa (Jetpack Compose + Firebase Firestore)

Aplikasi CRUD data siswa (nama, alamat, telpon) menggunakan Jetpack Compose, Navigation Compose, ViewModel, dan Cloud Firestore.

## Struktur Package

```
com.example.myfirebase
├── MainActivity.kt
├── modeldata
│   └── Siswa.kt               (Siswa, DetailSiswa, UIStateSiswa, StatusUiSiswa di viewmodel)
├── repositori
│   ├── ContainerApp.kt        (ContainerApp, DefaultContainerApp, AplikasiDataSiswa)
│   └── RepositorySiswa.kt     (interface + FirebaseRepositorySiswa)
├── ui.theme
│   ├── Color.kt
│   ├── Theme.kt
│   └── Type.kt
├── view
│   ├── controllNavigasi
│   │   └── PetaNavigasi.kt    (DataSiswaApp, HostNavigasi)
│   ├── route
│   │   ├── DestinasiNavigasi.kt
│   │   ├── DestinasiHome.kt
│   │   ├── DestinasiEntry.kt
│   │   ├── DestinasiDetail.kt
│   │   └── DestinasiEdit.kt
│   ├── HalamanHome.kt
│   ├── HalamanEntry.kt
│   ├── HalamanDetail.kt
│   ├── HalamanEdit.kt
│   └── SiswaTopAppBar.kt
└── viewmodel
    ├── HomeViewModel.kt       (StatusUiSiswa)
    ├── EntryViewModel.kt
    ├── DetailViewModel.kt     (DetailUiState)
    ├── EditViewModel.kt
    └── PenyediaViewModel.kt
```

## Alur Aplikasi

1. **Home** — menampilkan daftar siswa dari koleksi Firestore `siswa`, tombol `+` untuk tambah siswa.
2. **Entry** — form tambah siswa (nama, alamat, telpon), tombol Submit aktif jika semua kolom terisi.
3. **Detail** — menampilkan detail siswa, tombol Edit dan Hapus (dengan dialog konfirmasi).
4. **Edit** — form edit siswa, tombol Edit untuk menyimpan perubahan.

## Setup Firebase

1. Buka [Firebase Console](https://console.firebase.google.com) → **Add project**.
2. Di Project Overview → **Add app** → **Android**:
   - Android package name: `com.example.myfirebase`
   - Download `google-services.json`.
3. Letakkan `google-services.json` di folder `app/`.
   Plugin `com.google.gms.google-services` akan aktif otomatis saat file tersebut ada.
4. Buka menu **Firestore Database** → **Create database** → pilih mode test/location terdekat.
5. Jalankan aplikasi dari Android Studio.

> Tanpa `google-services.json`, project tetap bisa di-build, tetapi aplikasi akan gagal saat start karena Firebase belum terinisialisasi.
