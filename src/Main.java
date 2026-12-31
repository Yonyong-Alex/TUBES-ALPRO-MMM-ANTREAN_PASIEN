import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean berjalan = true;

            while (berjalan) {
                tampilkanMenu();
                System.out.print("Pilih menu (0-6): ");

                if (!scanner.hasNextLine()) {
                    break;
                }
                String pilihan = scanner.nextLine().trim();
                System.out.println();

                switch (pilihan) {
                    case "1":
                        tampilkanInfoData();
                        break;
                    case "2":
                        demoSorting();
                        break;
                    case "3":
                        demoSearching();
                        break;
                    case "4":
                        jalankanEksperimenSorting();
                        break;
                    case "5":
                        jalankanEksperimenSearching();
                        break;
                    case "6":
                        jalankanSemuaDanEksporCsv();
                        break;
                    case "0":
                        System.out.println("Program selesai. Terima kasih.");
                        berjalan = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid. Masukkan angka 0 sampai 6.");
                        break;
                }
                System.out.println();
            }
        }
    }

    private static void tampilkanMenu() {
        System.out.println("==============================================================");
        System.out.println("  TUBES ALPRO - KELOMPOK 3 (KELAS F)");
        System.out.println("  Studi Kasus: " + DataGenerator.NAMA_KASUS + " (" + DataGenerator.ATRIBUT + ")");
        System.out.println("==============================================================");
        System.out.println("1. Lihat Info Dataset, 20 Data Awal & Target Searching");
        System.out.println("2. Demo Cepat Sorting (Insertion Sort & Quick Sort)");
        System.out.println("3. Demo Cepat Searching (Fibonacci & Interpolation Search)");
        System.out.println("4. Jalankan Eksperimen Sorting (24 Skenario, 5 Run)");
        System.out.println("5. Jalankan Eksperimen Searching (32 Skenario, 5 Run)");
        System.out.println("6. Jalankan Semua & Ekspor CSV Final ke results/");
        System.out.println("0. Keluar");
        System.out.println("==============================================================");
    }

    private static void tampilkanInfoData() {
        int[] data = DataGenerator.buatRandom(DataGenerator.JUMLAH_DATA_UTAMA);

        int min = data[0];
        int max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) {
                min = data[i];
            }
            if (data[i] > max) {
                max = data[i];
            }
        }

        System.out.println("=== INFORMASI DATASET UTAMA ===");
        System.out.println("Studi kasus   : " + DataGenerator.NAMA_KASUS + " (Kode: " + DataGenerator.STUDI_KASUS + ")");
        System.out.println("Atribut       : " + DataGenerator.ATRIBUT);
        System.out.println("Jumlah data   : " + data.length);
        System.out.println("Rentang acak  : " + DataGenerator.NILAI_MIN + " - " + DataGenerator.NILAI_MAKS);
        System.out.println("Seed Random   : " + DataGenerator.SEED);
        System.out.print("20 data awal  : ");
        cetakSampel(data, 20);
        System.out.println("Nilai minimum : " + min);
        System.out.println("Nilai maksimum: " + max);

        System.out.println("\n=== TARGET UJI SEARCHING (SEMUA UKURAN DATA) ===");
        System.out.printf("%-8s | %8s | %8s | %8s | %15s%n",
                "Ukuran", "Awal", "Tengah", "Akhir", "Tidak ditemukan");
        System.out.println("-".repeat(59));

        for (int n : SortingExperiment.UKURAN_DATA) {
            int[] asc = DataGenerator.buatAscending(n);
            int[] target = DataGenerator.buatTarget(asc);
            System.out.printf("%-8d | %8d | %8d | %8d | %15d%n",
                    n, target[0], target[1], target[2], target[3]);
        }
    }

    private static void demoSorting() {
        int[] contoh = {35, 12, 48, 7, 26, 19, 41};
        System.out.println("=== DEMO SORTING (CONTOH KECIL: 7 ELEMEN) ===");
        System.out.print("Sebelum        : ");
        cetakSampel(contoh, 20);

        int[] salinIns = DataGenerator.salin(contoh);
        InsertionSort.Result resIns = InsertionSort.sort(salinIns);
        System.out.print("Insertion Sort : ");
        cetakSampel(salinIns, 20);
        System.out.println("  Valid: " + InsertionSort.isSortedAscending(salinIns)
                + " | Perbandingan: " + resIns.comparisons
                + " | Waktu: " + resIns.executionTimeNs + " ns");

        int[] salinQuick = DataGenerator.salin(contoh);
        QuickSort.Result resQuick = QuickSort.sort(salinQuick);
        System.out.print("Quick Sort     : ");
        cetakSampel(salinQuick, 20);
        System.out.println("  Valid: " + InsertionSort.isSortedAscending(salinQuick)
                + " | Perbandingan: " + resQuick.comparisons
                + " | Waktu: " + resQuick.executionTimeNs + " ns");

        System.out.println("\n=== DEMO SORTING (100 DATA ANTREAN PASIEN) ===");
        jalankanSatuDemoSort("Random    ", DataGenerator.buatRandom(100));
        jalankanSatuDemoSort("Ascending ", DataGenerator.buatAscending(100));
        jalankanSatuDemoSort("Descending", DataGenerator.buatDescending(100));
    }

    private static void jalankanSatuDemoSort(String label, int[] dataAwal) {
        int[] salinIns = DataGenerator.salin(dataAwal);
        InsertionSort.Result resIns = InsertionSort.sort(salinIns);
        System.out.println(label + " | Insertion Sort | Valid: "
                + InsertionSort.isSortedAscending(salinIns)
                + " | Banding: " + resIns.comparisons
                + " | Waktu: " + resIns.executionTimeNs + " ns");

        int[] salinQuick = DataGenerator.salin(dataAwal);
        QuickSort.Result resQuick = QuickSort.sort(salinQuick);
        System.out.println(label + " | Quick Sort     | Valid: "
                + InsertionSort.isSortedAscending(salinQuick)
                + " | Banding: " + resQuick.comparisons
                + " | Waktu: " + resQuick.executionTimeNs + " ns");
    }

    private static void demoSearching() {
        int[] data = DataGenerator.buatAscending(100);
        int[] targets = DataGenerator.buatTarget(data);
        FibonacciSearch fib = new FibonacciSearch();

        System.out.println("=== DEMO SEARCHING (100 DATA ASCENDING) ===");
        for (int t = 0; t < SearchingExperiment.POSISI_TARGET.length; t++) {
            String posisi = SearchingExperiment.POSISI_TARGET[t];
            int target = targets[t];

            long mulaiFib = System.nanoTime();
            int idxFib = fib.search(data, target);
            long waktuFib = System.nanoTime() - mulaiFib;

            InterpolationSearch.SearchResult resInterp = InterpolationSearch.search(data, target);

            System.out.printf("%-15s (target=%4d) | Fib: idx=%3d, banding=%2d, waktu=%6d ns | Interp: idx=%3d, banding=%2d, waktu=%6d ns%n",
                    posisi, target,
                    idxFib, fib.getJumlahPerbandingan(), waktuFib,
                    resInterp.index, resInterp.comparisons, resInterp.executionTimeNs);
        }
    }

    private static void jalankanEksperimenSorting() {
        System.out.println("Menjalankan 24 skenario sorting (" + SortingExperiment.MIN_PENGULANGAN + " pengulangan)...");
        List<ResultAnalyzer.SortingRow> hasil =
                SortingExperiment.runAllExperiments(SortingExperiment.MIN_PENGULANGAN);

        System.out.println();
        ResultAnalyzer.cetakTabelSorting(hasil);
        System.out.println("\nTotal skenario selesai: " + hasil.size() + " skenario.");
    }

    private static void jalankanEksperimenSearching() {
        System.out.println("Menjalankan 32 skenario searching (" + SearchingExperiment.MIN_PENGULANGAN + " pengulangan)...");
        List<ResultAnalyzer.SearchingRow> hasil =
                SearchingExperiment.runAllExperiments(SearchingExperiment.MIN_PENGULANGAN);

        System.out.println();
        ResultAnalyzer.cetakTabelSearching(hasil);
        System.out.println("\nTotal skenario selesai: " + hasil.size() + " skenario.");
    }

    private static void jalankanSemuaDanEksporCsv() {
        System.out.println("Menjalankan seluruh eksperimen (56 skenario) dalam satu sesi...");
        List<ResultAnalyzer.SortingRow> hasilSorting =
                SortingExperiment.runAllExperiments(SortingExperiment.MIN_PENGULANGAN);
        List<ResultAnalyzer.SearchingRow> hasilSearching =
                SearchingExperiment.runAllExperiments(SearchingExperiment.MIN_PENGULANGAN);

        System.out.println();
        ResultAnalyzer.cetakTabelSorting(hasilSorting);
        System.out.println();
        ResultAnalyzer.cetakTabelSearching(hasilSearching);

        try {
            ResultAnalyzer.simpanSemuaHasil(hasilSorting, hasilSearching);
            System.out.println("\nCSV final berhasil disimpan ke:");
            System.out.println("- " + ResultAnalyzer.DEFAULT_SORTING_CSV);
            System.out.println("- " + ResultAnalyzer.DEFAULT_SEARCHING_CSV);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan CSV final: " + e.getMessage());
        }
    }

    private static void cetakSampel(int[] data, int maxCount) {
        int batas = Math.min(data.length, maxCount);
        for (int i = 0; i < batas; i++) {
            System.out.print(data[i] + " ");
        }
        if (data.length > maxCount) {
            System.out.print("... (" + data.length + " elemen total)");
        }
        System.out.println();
    }
}