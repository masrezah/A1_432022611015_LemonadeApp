# Lemonade App — Jetpack Compose

Aplikasi **Lemonade** adalah penyelesaian practice problem Google Developer Codelab mengenai click handler, perubahan gambar dinamis, conditional logic, dan state pada Jetpack Compose.

## Identitas

- Nama: **[ISI NAMA]**
- NIM: **[ISI NIM]**
- Kelas: **[ISI KELAS]**
- Nama repositori: **[KELAS]_[NIM]_LemonadeApp**

> Ganti data identitas sebelum repositori dikumpulkan.

## Fitur

- Empat state berurutan: pohon lemon, peras lemon, minum lemonade, dan gelas kosong.
- Jumlah perasan dibuat acak antara **2 sampai 4 ketukan** setiap kali lemon baru dipilih.
- Gambar dan teks berubah secara dinamis berdasarkan state.
- State disimpan dengan `rememberSaveable` sehingga aman terhadap recomposition dan perubahan konfigurasi sederhana.
- Semua gambar memiliki `contentDescription` untuk aksesibilitas.
- Tampilan mengikuti spesifikasi codelab: teks 18sp, jarak 16dp, border 2dp, radius 4dp, dan RGB 105/205/216.
- Tersedia instrumented UI tests untuk memeriksa alur aplikasi.

## Alur Aplikasi

```text
Pohon Lemon
    ↓ klik
Peras Lemon (acak 2–4 kali)
    ↓ selesai
Minum Lemonade
    ↓ klik
Gelas Kosong
    ↓ klik
Kembali ke Pohon Lemon
```

## Teknologi

- Kotlin 2.1.0
- Jetpack Compose
- Material 3
- Android Gradle Plugin 8.8.0
- Compile/Target SDK 35
- Minimum SDK 24

## Menjalankan Proyek

1. Ekstrak folder proyek.
2. Buka folder **LemonadeApp_10of10** melalui Android Studio.
3. Tunggu Gradle Sync selesai.
4. Pilih emulator/perangkat Android.
5. Klik **Run**.

Build melalui terminal:

```bash
./gradlew assembleDebug
```

Windows:

```bat
gradlew.bat assembleDebug
```

## Menjalankan Pengujian

Hubungkan emulator atau perangkat, kemudian jalankan:

```bash
./gradlew connectedAndroidTest
```

## Checklist Penilaian

- [x] Empat state aplikasi tersedia.
- [x] Gambar dapat diklik.
- [x] Random squeeze 2–4 ketukan.
- [x] Gambar dan teks berubah sesuai state.
- [x] Aset resmi berada di `res/drawable`.
- [x] String dipisahkan ke `strings.xml`.
- [x] `contentDescription` tersedia.
- [x] Desain mengikuti ukuran codelab.
- [x] `.gitignore` mengabaikan `build/` dan `local.properties`.
- [x] Commit memiliki pesan deskriptif.
- [x] UI tests tersedia.
- [ ] Identitas mahasiswa telah diisi.
- [ ] Repositori GitHub telah dibuat Public.
- [ ] URL GitHub telah dikumpulkan ke E-Learning.

## Sumber

Google Developer Codelab — *Practice: Click behavior / Lemonade App*.
Aset vector drawable berasal dari repositori resmi Google Developer Training dan digunakan sesuai lisensi Apache 2.0.
