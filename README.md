# TUBES-ALPRO-MMM-ANTREAN_PASIEN

Tugas Besar Mata Kuliah **Algoritma dan Pemrograman** — **Kelompok 3, Kelas F**  
Implementasi dan analisis perbandingan algoritma *Sorting* dan *Searching* menggunakan Java pada studi kasus **Antrean Pasien**.

## Identitas Kelompok

| No. | Nama | NIM | Peran |    
| :--- | :--- | :--- | :--- |
| 1 | Muhammad Excel | `202510370110260` | Koordinator Proyek |
| 2 | Muaz Izzuddin Syarif Hikmatiar | `202510370110234` | Anggota |
| 3 | Muhammad Alim Fakhir | `202510370110225` | Anggota |

## Ringkasan Ketentuan Tugas

- **Studi Kasus:** Antrean Pasien (`studiKasus = 3`)
- **Atribut Data:** Nomor Antrean (rentang `1–10.000`, duplikasi diperbolehkan)
- **Data Utama:** 10.000 elemen dalam array satu dimensi `int[]` menggunakan `Random(42)`
- **Ukuran Eksperimen:** `100`, `1.000`, `5.000`, dan `10.000` elemen
- **Algoritma Sorting:** Insertion Sort & Quick Sort (*ascending*; kondisi data: *Random*, *Ascending*, *Descending*)
- **Algoritma Searching:** Fibonacci Search & Interpolation Search (wajib data terurut *ascending*; target: *Awal*, *Tengah*, *Akhir*, *Tidak ditemukan* — target identik untuk kedua algoritma)
- **Standar Pengukuran:** `System.nanoTime()`, minimal 5 pengulangan (dirata-ratakan), tanpa memasukkan waktu I/O atau cetak layar, dan array dikembalikan ke kondisi awal sebelum pengulangan berikutnya
- **Definisi Penghitung:**
    - *Sorting:* setiap perbandingan dua elemen (terjadi pertukaran maupun tidak)
    - *Searching:* setiap pemeriksaan nilai elemen terhadap target

## Pembagian Tugas

| Anggota | File Java | Grafik Wajib | Bagian Laporan |
| :--- | :--- | :--- | :--- |
| **Muhammad Excel** | `DataGenerator.java`, `InsertionSort.java`, `SortingExperiment.java`, `ResultAnalyzer.java`, `Main.java` (integrasi) | Grafik 2: Jumlah perbandingan Insertion Sort vs. Quick Sort | Studi kasus, Data Generator, konsep Insertion Sort, serta merangkum Pendahuluan, Metodologi Eksperimen, Kesimpulan, & pengecekan konsistensi akhir |
| **Muaz Izzuddin Syarif Hikmatiar** | `QuickSort.java`, `FibonacciSearch.java` | Grafik 1: Waktu eksekusi Insertion Sort vs. Quick Sort | Konsep & kompleksitas (Big-O) Quick Sort dan Fibonacci Search, tabel hasil Sorting, serta perbandingan Insertion Sort vs. Quick Sort (termasuk *Ascending* & *Descending*) |
| **Muhammad Alim Fakhir** | `InterpolationSearch.java`, `SearchingExperiment.java` | Grafik 3: Waktu eksekusi Fibonacci Search vs. Interpolation Search<br>Grafik 4: Jumlah perbandingan Fibonacci Search vs. Interpolation Search | Konsep & kompleksitas (Big-O) Interpolation Search, tabel hasil Searching, serta perbandingan Fibonacci Search vs. Interpolation Search |

## Rencana Struktur Repository

*(Rekomendasi tambahan tim untuk memudahkan kolaborasi modular)*

```text
TUBES-ALPRO-MMM-ANTREAN_PASIEN/
├── README.md
├── .gitignore
├── src/
│   ├── Main.java
│   ├── DataGenerator.java
│   ├── InsertionSort.java
│   ├── QuickSort.java
│   ├── FibonacciSearch.java
│   ├── InterpolationSearch.java
│   ├── SortingExperiment.java
│   ├── SearchingExperiment.java
│   └── ResultAnalyzer.java
├── results/      # Output tabel eksperimen (CSV) dan 4 grafik perbandingan
└── docs/         # PDF panduan, draf laporan, dan catatan demonstrasi
```

## Alur Kerja Git (Branch & Pull Request)

1. Selalu tarik perubahan terbaru dari `main` (**Update Project / Pull**) sebelum mulai mengerjakan kode.
2. Jangan *push* langsung ke `main` setelah kerangka awal siap—kerjakan tugas di *branch* masing-masing:
    - Excel: `feat/excel-core` (atau per fitur, misal `feat/data-generator`)    
    - Muaz: `feat/muaz-quicksort-fibonacci`
    - Alim: `feat/alim-interpolation-search`
3. Lakukan *commit* rutin dengan pesan yang jelas (`feat:`, `fix:`, `docs:`).
4. Buat **Pull Request (PR)** ke `main` di GitHub untuk dicek dan di-*merge* oleh koordinator.
5. Semua angka pada tabel dan grafik wajib berasal dari hasil eksekusi asli program Java.