# Modul3

# Sistem Pemesanan Tiket Konser
**Mata Kuliah:** Pemrograman Lanjut  
**Semester:** 2025/2026  
**Universitas Muhammadiyah Malang**

---

## Deskripsi
Program ini merupakan simulasi sederhana sistem pemesanan tiket konser.  
Pengguna dapat melihat daftar event konser yang tersedia, memilih konser yang ingin dibeli, menentukan jumlah tiket, dan sistem akan menghitung total harga tiket yang harus dibayar.

Program ini juga dilengkapi dengan validasi input dan pembatasan jumlah tiket yang dapat dibeli agar tidak melebihi stok yang tersedia.

---

##  Struktur Program
src
modul/Event.java
Pemesanan.java

SistemPemesananTiket.java

---

## Penjelasan Kelas

### 1️⃣ `Event.java`
Berfungsi untuk menyimpan data setiap konser.

**Atribut:**
- `nama` → Nama event konser.
- `lokasi` → Lokasi penyelenggaraan konser.
- `hargaTiket` → Harga satu tiket konser.
- `sisaTiket` → Jumlah tiket yang masih tersedia.

**Method Utama:**
- `pesanTiket(int jumlah)` → Mengurangi jumlah tiket jika pembelian valid.
- Getter & Setter untuk setiap atribut.

---

### 2️⃣ `Pemesanan.java`
Menangani proses transaksi pembelian tiket oleh pembeli.

**Atribut:**
- `namaPembeli` → Nama pelanggan yang membeli tiket.
- `event` → Objek event konser yang dipilih.
- `jumlahTiket` → Jumlah tiket yang dibeli.
- `totalHarga` → Total harga yang harus dibayar.

**Method Utama:**
- `ValidateInput()` → Melakukan validasi agar nama pembeli tidak kosong dan jumlah tiket tidak negatif.
- `tampilkanStruk()` → Menampilkan hasil pembelian berupa struk transaksi.

---

### 3️⃣ `SistemPemesananTiket.java`
Merupakan class utama yang berisi fungsi `main()`.  
Mengatur alur input dari user dan pemrosesan pembelian tiket.

**Fungsi Utama:**
- Menampilkan daftar konser yang tersedia.
- Meminta input nomor event dan jumlah tiket dari pengguna.
- Memvalidasi pembelian (stok tiket mencukupi).
- Menampilkan hasil struk pembelian.

---

##  Contoh Alur Program
===== DAFTAR EVENT =====

Konser Coldplay - Jakarta (Rp1500000)

Sound of Java - Malang (Rp250000)

Jazz Night - Surabaya (Rp400000)

Masukkan nomor event yang ingin dipesan: 2
Masukkan nama pembeli: Rico Agista
Masukkan jumlah tiket: 2

===== STRUK PEMBELIAN =====
Nama Pembeli : Rico Agista
Event : Sound of Java
Lokasi : Malang
Jumlah Tiket : 2
Total Harga : Rp500000
Sisa Tiket : 48

Terima kasih telah melakukan pemesanan!


Pilih:
- **Scope:** Whole Project
- **Output Directory:** `/JavaDoc`
- **Format:** HTML

Hasilnya akan berisi deskripsi lengkap setiap class, atribut, dan method.

---

##  Fitur Tambahan
- Validasi input (nama pembeli wajib diisi, jumlah tiket tidak boleh negatif).
- Penanganan error dengan `try-catch`.
- Pengurangan stok tiket otomatis setelah pemesanan berhasil.
- Struktur OOP yang modular menggunakan package `modul`.

---

##  Pembuat
**Nama:** Rico Agista  
**NIM:** (isi sesuai NIM kamu)  
**Mata Kuliah:** Pemrograman Lanjut  
**Dosen Pengampu:** —

---

📄 **Versi:** 1.0  
🕓 **Terakhir Diperbarui:** Oktober 2025
