# Laporan Praktikum PBO - Jobsheet 12
## GUI dan Event Handling

## Identitas

| Keterangan | Data |
| --- | --- |
| **Nama** | Muhammad Farhan |
| **NIM** | 264107023002 |
| **No** | 14 |
| **Kelas** | TI 2G |

---

## Tujuan Praktikum

1. Membuat antarmuka aplikasi desktop menggunakan Java Swing.
2. Memahami penggunaan `JFrame`, `JTextField`, `JComboBox`, `JButton`, dan `JTable`.
3. Menghubungkan aksi pengguna dengan program melalui `ActionListener` dan `MouseListener`.
4. Menerapkan operasi tambah, ubah, hapus, dan cari pada data kategori dan buku.
5. Memisahkan tampilan aplikasi dari pengelolaan data melalui class backend.

## Dasar Teori

**GUI (Graphical User Interface)** adalah antarmuka yang memungkinkan pengguna berinteraksi dengan program melalui komponen visual seperti tombol, kolom teks, kotak pilihan, dan tabel. Java Swing menyediakan komponen tersebut, antara lain `JFrame` sebagai jendela utama dan `JTable` untuk menampilkan data berbentuk baris dan kolom.

**Event handling** adalah mekanisme untuk merespons tindakan pengguna. Aksi tombol dapat ditangani melalui `ActionListener`, sedangkan klik pada baris tabel dapat ditangani melalui `MouseListener`. Ketika event terjadi, program menjalankan method handler yang sesuai.

**Model tabel** mengatur data yang ditampilkan oleh `JTable`. Pada proyek ini, `DefaultTableModel` diisi ulang dari data backend setiap kali data ditampilkan atau diperbarui. Class `Kategori` dan `Buku` menyediakan operasi pengelolaan data, sedangkan `FrmKategori` dan `FrmBuku` menangani antarmuka.

---

## Percobaan

### Percobaan 1: Menampilkan Data Backend

![Output pengujian data kategori dan buku](./src/img/Langkah%201.png)

Class `TesBackend` mengambil seluruh kategori melalui `getAll()`, kemudian mencari buku dengan ID 1 melalui `getById(1)`. Output memperlihatkan tiga data kategori awal dan buku “Timun Mas” beserta kategorinya.

**Hasil pengamatan**

| Bagian program | Hasil |
| --- | --- |
| `new Kategori().getAll()` | Mengembalikan Novel, Referensi, dan Komik |
| `new Buku().getById(1)` | Mengembalikan buku Timun Mas dengan kategori Novel |
| Output program | Data tampil pada jendela Output NetBeans |

### Percobaan 2: Form Kategori

![Form pengelolaan kategori](./src/img/Langkah%203.png)

Form `FrmKategori` menampilkan ID, nama, dan keterangan kategori. Tombol **Simpan** menambahkan kategori baru atau memperbarui kategori yang dipilih. Tombol **Tambah** mengosongkan form, **Hapus** menghapus baris yang dipilih setelah konfirmasi, dan **Cari** menampilkan kategori yang cocok dengan kata kunci. Klik pada baris tabel memindahkan data kategori ke form.

**Hasil pengamatan**

| Event | Respons program |
| --- | --- |
| Klik **Simpan** dengan nama terisi | Data kategori disimpan dan tabel diperbarui |
| Klik **Simpan** dengan nama kosong | Program menampilkan pesan bahwa nama wajib diisi |
| Klik baris tabel | Data pada baris dipindahkan ke field form |
| Klik **Tambah** | Field dikosongkan dan pilihan tabel dibersihkan |
| Klik **Hapus** tanpa memilih baris | Program meminta pengguna memilih data terlebih dahulu |
| Klik **Cari** | Tabel menampilkan hasil pencarian nama atau keterangan |

### Percobaan 3: Form Buku

Form `FrmBuku` mengelola ID, kategori, judul, penulis, dan penerbit. Pilihan kategori diambil dari data `Kategori` dan ditampilkan melalui `JComboBox`. Tabel buku menampilkan data yang disediakan backend. Klik baris mengisi form untuk diedit atau dihapus.

**Hasil pengamatan**

| Event | Respons program |
| --- | --- |
| Klik **Simpan** dengan judul terisi | Data buku ditambahkan atau diperbarui, lalu tabel dimuat ulang |
| Klik **Simpan** dengan judul kosong | Program menampilkan pesan bahwa judul wajib diisi |
| Klik baris tabel | Data buku, termasuk kategori, dipindahkan ke form |
| Klik **Tambah Baru** | Field dikosongkan dan pilihan tabel dibersihkan |
| Klik **Hapus** | Data pada baris terpilih dihapus setelah konfirmasi |
| Klik **Cari** | Tabel menampilkan buku yang cocok dengan judul, penerbit, atau penulis |

---

## Tugas: Aplikasi Pengelolaan Perpustakaan

![Form kategori dengan data contoh](./src/img/Langkah%203.png)

Proyek menggabungkan form kategori dan buku dengan class backend masing-masing. Data awal kategori adalah Novel, Referensi, dan Komik. Data awal buku adalah Timun Mas, Aljabar Linier, dan Bintang Terang. Method `save()`, `getAll()`, `getById()`, `search()`, dan `delete()` menangani operasi data yang dipanggil oleh form.

Data proyek disimpan di `ArrayList` statis di dalam class backend, sehingga perubahan tersedia selama aplikasi berjalan. Data tidak disimpan ke basis data atau berkas; data akan kembali ke data awal ketika aplikasi dijalankan ulang.
