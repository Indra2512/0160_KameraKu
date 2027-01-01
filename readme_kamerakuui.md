# KameraKu

**Aplikasi Manajemen Inventaris dan Penyewaan Kamera Khusus Admin Berbasis Android**

| | |
| :--- | :--- |
| **Nama Lengkap** | Indra Ardian *(sesuaikan jika perlu)* |
| **NIM** | *(Isi NIM kamu)* |
| **Kelas** | *(Isi Kelas kamu)* |
| **Mata Kuliah** | Pemrograman Aplikasi Mobile (PAM) |
| **Program Studi** | Teknologi Informasi, Fakultas Teknik, UMY |

---

## 1. Deskripsi Singkat

**KameraKu** adalah aplikasi Android khusus **Admin** untuk mendigitalisasi pengelolaan inventaris peralatan kamera, manajemen unit fisik, dan pencatatan penyewaan. Aplikasi ini terhubung ke REST API backend (Express.js + PostgreSQL) dalam satu alur kerja: autentikasi admin → manajemen katalog alat → manajemen status unit (`AVAILABLE` / `MAINTENANCE` / `RENTED`) → pencatatan transaksi penyewaan.

---

## 2. Repository Proyek

Proyek ini dibagi menjadi dua repository terpisah:

| Komponen | Repository | Keterangan |
| :--- | :--- | :--- |
| **Mobile (Android)** | `KameraKuUI` | Repository ini: aplikasi Android (Kotlin, Jetpack Compose) |
| **Backend (REST API)** | `KameraKu` | REST API (Express.js), autentikasi JWT, dan basis data PostgreSQL |

---

## 3. Teknologi yang Digunakan

* **Klien Android:** Kotlin, Jetpack Compose (Material 3), MVVM Architecture, Navigation Compose
* **Jaringan:** Retrofit 2 (konverter Gson), OkHttp 3 + Logging Interceptor
* **Konfigurasi Jaringan Lokal:** `android:usesCleartextTraffic="true"` dan `res/xml/network_security_config.xml` (`10.0.2.2`, `127.0.0.1`, `localhost`)
* **Autentikasi:** JWT (Bearer Token) yang disimpan secara lokal melalui `TokenStorage`
* **Backend & Data:** REST API Express.js (port `3000`) + basis data relasional **PostgreSQL**
* **Entitas Utama:** Accounts (Admin), Equipments, Units, Rentals

---

## 4. Dokumen Proyek

* *(Tambahkan tautan dokumen SRS / ERD / Dokumentasi API jika ada)*

---

## 5. Progress Mingguan (Weekly Progress)

### 🗓️ Minggu ke-1

Belum ada progres. *(Silakan sesuaikan tanggal dan detail jika ada)*

### 🗓️ Minggu ke-2

*(Sesuaikan tanggal — contoh: November 2026)*

* **Aktivitas:** Perancangan kebutuhan sistem, struktur arsitektur 2 repository (Backend Express.js + PostgreSQL dan Android Kotlin Jetpack Compose), serta skema entitas utama (Admin, Alat, Unit, Sewa).
* **Output:** Rancangan arsitektur dan basis data KameraKu.
* **Status:** Selesai.

### 🗓️ Minggu ke-3

*(Sesuaikan tanggal — contoh: Desember 2026)*

* **Aktivitas (Backend):** Pengembangan REST API **KameraKu** menggunakan Express.js dan PostgreSQL mencakup `config/database.js`, `models`, `controllers`, `services`, `validations`, `middlewares` (JWT auth & validasi), dan `routes` (`auth`, `equipment`, `rental`).
* **Output:** Server REST API berjalan lokal pada `http://localhost:3000` dan terhubung ke PostgreSQL.
* **Status:** Selesai.

### 🗓️ Minggu ke-4

**Minggu, 27 Desember 2026**

* **Aktivitas (Android):** Penyusunan proyek **KameraKuUI** dengan Jetpack Compose + MVVM mencakup:
  * Konfigurasi jaringan (`APIClient.kt`, `KameraKuApiService.kt`, `AndroidManifest.xml`, dan `res/xml/network_security_config.xml`).
  * Penyimpanan token (`TokenStorage.kt`) dan *Models* (`AuthModels.kt`, `EquipmentModels.kt`, dll.).
  * Antarmuka layar (`LoginScreen`, `RegisterScreen`, `EquipmentListScreen`, `EquipmentFormScreen`, `UnitListScreen`, `RentalListScreen`, `RentalFormScreen`) serta navigasi (`KameraKuNavGraph.kt`).
  * Integrasi `ViewModel` (`AuthViewModel`, `EquipmentViewModel`, `RentalViewModel`) di `MainActivity.kt`.
* **Output:** Aplikasi Android berhasil ter-build tanpa error resource/manifest.
* **Status:** Selesai.

### 🗓️ Minggu ke-5

**Jumat, 1 Januari 2027**

* **Aktivitas (Integrasi & Pengujian):**
  * Mengatasi kendala koneksi emulator Android (`Medium Phone API 37.0`) yang mengalami *timeout* pada `10.0.2.2:3000` dengan menerapkan `adb reverse tcp:3000 tcp:3000` dan mengarahkan `BASE_URL` di `APIClient.kt` ke `http://127.0.0.1:3000/api/`.
  * Verifikasi koneksi backend menggunakan Postman dan **Logcat** (`OkHttp`).
  * Pengujian registrasi/login admin dan penampilan data inventaris langsung dari PostgreSQL ke layar **KameraKu - Alat**.
  * Identifikasi dan perbaikan UI/UX pada manajemen status unit (`Maintenance`) dan formulir **Catat Penyewaan** (`RentalFormScreen.kt`).
* **Output:** Aplikasi Android berhasil terhubung ke backend lokal dan menampilkan data dari PostgreSQL; dokumentasi `README.md` siap diunggah ke GitHub.
* **Status:** Selesai.

---

## 6. Cara Menjalankan Proyek (Lokal)

1. **Jalankan Backend (`KameraKu`):**
   ```bash
   npm run dev
   ```
   Pastikan muncul pesan `Server KameraKu aktif di http://localhost:3000`.
2. **Hubungkan Emulator / HP Fisik ke Backend (`adb reverse`):**
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" reverse tcp:3000 tcp:3000
   ```
   *(Jalankan ulang jika emulator atau PC di-restart).*
3. **Jalankan Aplikasi Android (`KameraKuUI`):**
   Buka di Android Studio, pastikan `BASE_URL` di `APIClient.kt` mengarah ke `http://127.0.0.1:3000/api/`, lalu klik **Run** (`Shift + F10`).