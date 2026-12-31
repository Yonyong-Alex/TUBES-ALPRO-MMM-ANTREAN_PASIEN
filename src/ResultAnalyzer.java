import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ResultAnalyzer {

    public static final String DEFAULT_SORTING_CSV = "results/sorting_results.csv";
    public static final String DEFAULT_SEARCHING_CSV = "results/searching_results.csv";

    /**
     * Representasi satu baris hasil eksperimen Sorting.
     */
    public static class SortingRow {
        public final String algoritma;
        public final int ukuran;
        public final String kondisi;
        public final double rataRataWaktuNs;
        public final double rataRataPerbandingan;
        public final int pengulangan;
        public final boolean valid;

        public SortingRow(
                String algoritma,
                int ukuran,
                String kondisi,
                double rataRataWaktuNs,
                double rataRataPerbandingan,
                int pengulangan,
                boolean valid
        ) {
            this.algoritma = algoritma;
            this.ukuran = ukuran;
            this.kondisi = kondisi;
            this.rataRataWaktuNs = rataRataWaktuNs;
            this.rataRataPerbandingan = rataRataPerbandingan;
            this.pengulangan = pengulangan;
            this.valid = valid;
        }
    }

    /**
     * Representasi satu baris hasil eksperimen Searching.
     */
    public static class SearchingRow {
        public final String algoritma;
        public final int ukuran;
        public final String posisiTarget;
        public final int nilaiTarget;
        public final int indeksDitemukan;
        public final double rataRataWaktuNs;
        public final double rataRataPerbandingan;
        public final int pengulangan;

        public SearchingRow(
                String algoritma,
                int ukuran,
                String posisiTarget,
                int nilaiTarget,
                int indeksDitemukan,
                double rataRataWaktuNs,
                double rataRataPerbandingan,
                int pengulangan
        ) {
            this.algoritma = algoritma;
            this.ukuran = ukuran;
            this.posisiTarget = posisiTarget;
            this.nilaiTarget = nilaiTarget;
            this.indeksDitemukan = indeksDitemukan;
            this.rataRataWaktuNs = rataRataWaktuNs;
            this.rataRataPerbandingan = rataRataPerbandingan;
            this.pengulangan = pengulangan;
        }
    }

    /**
     * Menghitung rata-rata dari kumpulan nilai pengukuran (misal waktu atau perbandingan).
     */
    public static double hitungRataRata(long[] nilai) {
        if (nilai == null || nilai.length == 0) {
            throw new IllegalArgumentException("Array nilai tidak boleh null atau kosong.");
        }

        long total = 0;
        for (long v : nilai) {
            total += v;
        }
        return (double) total / nilai.length;
    }

    /**
     * Mencetak tabel hasil eksperimen Sorting ke konsol sesuai format panduan.
     */
    public static void cetakTabelSorting(List<SortingRow> rows) {
        if (rows == null || rows.isEmpty()) {
            System.out.println("Belum ada data hasil sorting untuk ditampilkan.");
            return;
        }

        System.out.println("=== TABEL HASIL EKSPERIMEN SORTING ===");
        System.out.printf(Locale.US,
                "%-16s | %6s | %-10s | %20s | %15s | %3s | %s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata waktu (ns)", "Perbandingan", "Run", "Valid");
        System.out.println("-".repeat(93));

        for (SortingRow row : rows) {
            System.out.printf(Locale.US,
                    "%-16s | %6d | %-10s | %20.2f | %15.2f | %3d | %s%n",
                    row.algoritma,
                    row.ukuran,
                    row.kondisi,
                    row.rataRataWaktuNs,
                    row.rataRataPerbandingan,
                    row.pengulangan,
                    row.valid ? "Ya" : "Tidak");
        }
    }

    /**
     * Mencetak tabel hasil eksperimen Searching ke konsol sesuai format panduan.
     */
    public static void cetakTabelSearching(List<SearchingRow> rows) {
        if (rows == null || rows.isEmpty()) {
            System.out.println("Belum ada data hasil searching untuk ditampilkan.");
            return;
        }

        System.out.println("=== TABEL HASIL EKSPERIMEN SEARCHING ===");
        System.out.printf(Locale.US,
                "%-22s | %6s | %-15s | %6s | %6s | %20s | %12s | %3s%n",
                "Algoritma", "Ukuran", "Posisi target", "Target", "Indeks",
                "Rata-rata waktu (ns)", "Perbandingan", "Run");
        System.out.println("-".repeat(111));

        for (SearchingRow row : rows) {
            System.out.printf(Locale.US,
                    "%-22s | %6d | %-15s | %6d | %6d | %20.2f | %12.2f | %3d%n",
                    row.algoritma,
                    row.ukuran,
                    row.posisiTarget,
                    row.nilaiTarget,
                    row.indeksDitemukan,
                    row.rataRataWaktuNs,
                    row.rataRataPerbandingan,
                    row.pengulangan);
        }
    }

    /**
     * Mengekspor tabel hasil Sorting ke file CSV (UTF-8, pemisah koma, desimal titik).
     */
    public static void eksporCsvSorting(List<SortingRow> rows, String filePath) throws IOException {
        if (rows == null) {
            throw new IllegalArgumentException("Daftar hasil sorting tidak boleh null.");
        }
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Path file CSV tidak boleh kosong.");
        }

        Path path = Paths.get(filePath);
        ensureParentDirectory(path);

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write("Algoritma,Ukuran,Kondisi,Rata-rata Waktu (ns),Perbandingan,Pengulangan,Valid");
            writer.newLine();

            for (SortingRow row : rows) {
                String line = String.format(Locale.US,
                        "%s,%d,%s,%.2f,%.2f,%d,%s",
                        escapeCsv(row.algoritma),
                        row.ukuran,
                        escapeCsv(row.kondisi),
                        row.rataRataWaktuNs,
                        row.rataRataPerbandingan,
                        row.pengulangan,
                        row.valid ? "Ya" : "Tidak");
                writer.write(line);
                writer.newLine();
            }
        }
    }

    /**
     * Mengekspor tabel hasil Searching ke file CSV (UTF-8, pemisah koma, desimal titik).
     */
    public static void eksporCsvSearching(List<SearchingRow> rows, String filePath) throws IOException {
        if (rows == null) {
            throw new IllegalArgumentException("Daftar hasil searching tidak boleh null.");
        }
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Path file CSV tidak boleh kosong.");
        }

        Path path = Paths.get(filePath);
        ensureParentDirectory(path);

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write("Algoritma,Ukuran,Posisi Target,Nilai Target,Indeks Ditemukan,Rata-rata Waktu (ns),Perbandingan,Pengulangan");
            writer.newLine();

            for (SearchingRow row : rows) {
                String line = String.format(Locale.US,
                        "%s,%d,%s,%d,%d,%.2f,%.2f,%d",
                        escapeCsv(row.algoritma),
                        row.ukuran,
                        escapeCsv(row.posisiTarget),
                        row.nilaiTarget,
                        row.indeksDitemukan,
                        row.rataRataWaktuNs,
                        row.rataRataPerbandingan,
                        row.pengulangan);
                writer.write(line);
                writer.newLine();
            }
        }
    }

    /**
     * Menyimpan hasil eksperimen Sorting dan Searching sekaligus ke lokasi default folder results/.
     */
    public static void simpanSemuaHasil(
            List<SortingRow> sortingRows,
            List<SearchingRow> searchingRows
    ) throws IOException {
        eksporCsvSorting(sortingRows, DEFAULT_SORTING_CSV);
        eksporCsvSearching(searchingRows, DEFAULT_SEARCHING_CSV);
    }

    private static void ensureParentDirectory(Path path) throws IOException {
        Path parent = path.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
    }

    private static String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    // Pengujian mandiri khusus format tabel & ekspor CSV (BUKAN hasil eksperimen asli)
    public static void main(String[] args) {
        System.out.println("=== PENGUJIAN FORMAT ResultAnalyzer ===");
        System.out.println("CATATAN: Seluruh angka di bawah adalah DATA DUMMY uji format, bukan hasil eksperimen asli.\n");

        long[] contohPengulangan = {100, 120, 110, 130, 140};
        System.out.printf(Locale.US, "Uji hitungRataRata ({100, 120, 110, 130, 140}): %.2f%n%n",
                hitungRataRata(contohPengulangan));

        List<SortingRow> dummySorting = new ArrayList<>();
        dummySorting.add(new SortingRow("Dummy Sort A", 100, "Random", 1000.00, 100.00, 5, true));
        dummySorting.add(new SortingRow("Dummy Sort B", 100, "Ascending", 500.50, 50.00, 5, true));

        List<SearchingRow> dummySearching = new ArrayList<>();
        dummySearching.add(new SearchingRow("Dummy Search A", 100, "Awal", 111, 0, 200.00, 1.00, 5));
        dummySearching.add(new SearchingRow("Dummy Search B", 100, "Tidak ditemukan", 99999, -1, 350.25, 4.00, 5));

        cetakTabelSorting(dummySorting);
        System.out.println();
        cetakTabelSearching(dummySearching);

        String testSortingPath = "results/_uji_format_sorting.csv";
        String testSearchingPath = "results/_uji_format_searching.csv";

        try {
            eksporCsvSorting(dummySorting, testSortingPath);
            eksporCsvSearching(dummySearching, testSearchingPath);

            Path pSort = Paths.get(testSortingPath).toAbsolutePath();
            Path pSearch = Paths.get(testSearchingPath).toAbsolutePath();

            System.out.println("\nEkspor uji format selesai:");
            System.out.println("- " + pSort + " (" + Files.size(pSort) + " byte)");
            System.out.println("- " + pSearch + " (" + Files.size(pSearch) + " byte)");
            System.out.println("\nPenting: Hapus kedua file _uji_format_*.csv tersebut setelah selesai dicek agar folder results/ tetap bersih.");
        } catch (IOException e) {
            System.err.println("Gagal mengekspor CSV uji format: " + e.getMessage());
        }
    }
}