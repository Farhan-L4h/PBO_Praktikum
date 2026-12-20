# Laporan Praktikum PBO - Jobsheet 13
## Database dengan JDBC dan PostgreSQL

## Identitas

| Keterangan | Data |
| --- | --- |
| **Nama** | Muhammad Farhan |
| **NIM** | 264107023002 |
| **No** | 14 |
| **Kelas** | TI 2G |

---

## Tujuan Praktikum

1. Memetakan class, object, atribut, dan relasi ke tabel, baris, kolom, dan foreign key.
2. Membuat database PostgreSQL untuk aplikasi perpustakaan.
3. Menghubungkan Java dengan PostgreSQL menggunakan JDBC.
4. Menggunakan `PreparedStatement` dan `ResultSet` untuk membaca serta menulis data.
5. Mengganti backend memori Pertemuan 12 menjadi backend database tanpa mengubah API yang dipakai form.
6. Menangani pelanggaran foreign key dan menampilkan pesannya kepada pengguna.

## Dasar Teori

**JDBC (Java Database Connectivity)** adalah antarmuka standar Java untuk berkomunikasi dengan basis data. `DriverManager` membuat `Connection`, lalu `PreparedStatement` mengirim perintah SQL. Hasil query `SELECT` dibaca melalui `ResultSet`. Penggunaan tanda tanya (`?`) membuat nilai data dikirim terpisah dari teks SQL.

**Pemetaan objek-relasional** menghubungkan class `Kategori` dengan tabel `kategori`, dan satu object dengan satu baris. Atribut object dipetakan ke kolom; `idkategori` adalah primary key. Atribut `kategori` pada `Buku` direpresentasikan sebagai kolom foreign key `buku.idkategori` yang mengacu ke `kategori.idkategori`.

**Foreign key** menjaga integritas relasi. Kategori yang masih dirujuk oleh buku tidak bisa dihapus. Exception dari backend ditangkap form agar pengguna mendapat pesan yang dapat dipahami.

---

## Percobaan

### Percobaan 1: Membuat Database dan Tabel

Buat database `dbperpus` di pgAdmin, lalu jalankan `dbperpus.sql` melalui Query Tool yang tersambung ke database tersebut. Skrip membuat tabel `kategori` dan `buku`; kolom ID memakai identity column dan `buku.idkategori` memiliki foreign key. Data awal berisi tiga kategori dan tiga buku.

Query pemeriksaan relasi:

```sql
SELECT b.judul, k.nama
FROM buku b JOIN kategori k ON b.idkategori = k.idkategori;
```

Hasil yang diharapkan adalah Timun Mas—Novel, Aljabar Linier—Referensi, dan Bintang Terang—Novel.

**Dokumentasi:** 
![](./dokumentasi/success%20query.png)


### Percobaan 2: Menghubungkan Java ke PostgreSQL

`DBHelper` menjadi satu tempat untuk URL, user, password, dan pembuatan koneksi. `TestKoneksi` membuka koneksi dengan try-with-resources lalu menampilkan nama database.

Output ketika database dan PostgreSQL JDBC driver tersedia:

```text
Koneksi berhasil ke database: dbperpus
```

![Output TestKoneksi berhasil terhubung ke database dbperpuspbo](./dokumentasi/koneksi-jdbc.png)`TestKoneksi` berhasil membuka koneksi ke database `dbperpuspbo` melalui JDBC.

### Percobaan 3: Membaca Data Kategori

Method `getById()`, `getAll()`, dan `search()` mengambil data melalui `PreparedStatement`. Method privat `fromRow()` mengubah baris pada `ResultSet` menjadi object `Kategori`, sementara `query()` mengumpulkan baris hasil ke `ArrayList<Kategori>`. API method dipertahankan sehingga form kategori tetap memanggil method yang sama seperti pada Pertemuan 12.

### Percobaan 4: Menulis Data Kategori

Method `save()` menjalankan `INSERT` saat ID masih nol dan mengambil ID baru dari generated keys. Jika ID sudah tersedia, method menjalankan `UPDATE`. Method `delete()` menghapus baris berdasarkan ID. SQL untuk tambah, ubah, dan hapus dijalankan dengan `executeUpdate()`.

### Percobaan 5: Menangani Error Foreign Key

Penghapusan kategori di form dibungkus `try-catch`. Jika kategori masih dipakai oleh buku, tabel tidak berubah dan form menampilkan pesan: “Kategori tidak dapat dihapus karena masih dipakai oleh data buku.” Jika tidak ada buku yang merujuknya, penghapusan berhasil dan tabel dimuat ulang.

![Dialog penolakan hapus kategori yang masih digunakan oleh buku](./dokumentasi/error-foreign-key.png)Saat kategori masih direferensikan oleh data buku, database menolak penghapusan dan form menampilkan pesan kepada pengguna.

---

## Tugas: Memindahkan Backend Buku ke Database

Class `Buku` mempertahankan constructor, getter/setter, serta method publik `getById()`, `getAll()`, `search()`, `save()`, dan `delete()`. Penyimpanan `ArrayList`, penghitung ID, blok data awal, dan salinan object dihapus. Dengan demikian, `FrmBuku` dan `TestBackend` tetap memakai API yang sama.

Karena buku memiliki object `Kategori`, query baca menggabungkan `buku` dengan `kategori` memakai `JOIN`. `fromRow()` membangun object `Kategori` dari hasil join lalu memasangkannya ke object `Buku`. INSERT mengirim ID kategori sebagai foreign key dan membaca generated key untuk ID buku yang baru.

### Jawaban Pertanyaan

**a. Mengapa `PreparedStatement` memakai tanda `?`, dan apa yang terjadi jika SQL dirakit dengan penyambungan teks?**

Tanda `?` adalah parameter yang nilainya dikirim terpisah dari perintah SQL. Jika input seperti `Sci-fi's` disambungkan langsung ke teks SQL, tanda petik dapat merusak query; input berbahaya juga berisiko menjadi SQL injection. `PreparedStatement` menangani nilai itu sebagai data.

**b. Mengapa form hampir tidak berubah saat backend beralih dari memori ke database? Konsep OOP apa yang memungkinkan hal ini dan di mana kontraknya?**

Form bergantung pada method publik backend, bukan pada cara data disimpan. Kontrak method yang tetap (`getAll()`, `getById()`, `save()`, dan seterusnya) menerapkan abstraksi dan information hiding: implementasi database menggantikan implementasi ArrayList di dalam class yang sama. Kontrak tersebut berupa API method publik `Kategori` dan `Buku`.

**c. Sebutkan satu kelebihan dan satu kekurangan `DBHelper.getConnection()` yang membuka koneksi baru untuk setiap operasi.**

Kelebihannya, tiap operasi memiliki koneksi yang terisolasi dan resource dapat ditutup dengan try-with-resources. Kekurangannya, membuka koneksi berulang kali menambah waktu dan beban dibanding menggunakan connection pool.

---

## Hasil dan Batas Verifikasi

Koneksi JDBC berhasil ke `dbperpuspbo`, dan form menampilkan dialog saat penghapusan kategori ditolak oleh foreign key. Bukti kedua hasil tersebut disertakan pada bagian Percobaan.

## Kesimpulan

Penyimpanan data kategori dan buku dipindahkan dari memori ke PostgreSQL melalui JDBC. `PreparedStatement` menangani parameter query, `ResultSet` dipetakan menjadi object, generated key mengisi ID baru, dan foreign key menjaga relasi buku dengan kategori. Karena API backend tetap, form Pertemuan 12 dapat menggunakan implementasi database tanpa perubahan alur utama.



