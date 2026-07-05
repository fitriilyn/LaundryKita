# 🧺 LaundryKita

Aplikasi Manajemen Transaksi UMKM Laundry Berbasis Desktop (Java Swing) yang dirancang untuk mendigitalisasi pencatatan operasional transaksi harian agar lebih cepat, akurat, dan terstruktur. Proyek ini dikembangkan untuk memenuhi tugas besar Ujian Akhir Semester (UAS) mata kuliah Pemrograman Berorientasi Objek.

---

## ✨ Fitur Utama

Aplikasi ini mengintegrasikan seluruh elemen teknis yang diwajibkan dalam ketentuan UAS:
*   **Konsep Java I/O Stream:** Fitur otomatisasi **Cetak Nota** ke file fisik eksternal (`Nota_[ID].txt`) menggunakan `BufferedWriter` serta fitur **Buka Nota** untuk membaca kembali file teks tersebut ke dalam aplikasi melalui `BufferedReader` dan `JFileChooser`.
*   **Koneksi Database Relasional:** Sistem penyimpanan data transaksi kasir yang dinamis secara *real-time* memanfaatkan database **MySQL** dengan arsitektur JDBC.
*   **Multi-Threading (Background Process):** Fitur teks berjalan (*running text*) interaktif pada *header* aplikasi yang dieksekusi di latar belakang (*background thread*) menggunakan `Thread.sleep(300)` tanpa mengganggu responsivitas GUI utama.
*   **Antarmuka Visual Menarik (GUI):** Desain tata letak yang rapi menggunakan Java Swing, dilengkapi gambar latar belakang dekoratif dan ikon visual dinamis pada baris tabel sesuai dengan jenis layanan laundry yang dipilih (`TableCellRenderer`).
*   **Efek Suara (Audio):** Integrasi `AudioInputStream` untuk memutar efek suara interaktif saat kasir melakukan aksi penyimpanan data.

---

## 👥 Anggota Kelompok

*   Alinda Aulia Arniati - 24552011256
*   Syifa Lutfia Aulia - 24552011016
*   Fitri Liyani - 24552011166
*   Valen Rafael - 24552011034

---
