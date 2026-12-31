import java.util.ArrayList;
import java.util.List;

public class SearchingExperiment {

    public static final int[] UKURAN_DATA = {100, 1000, 5000, 10000};
    public static final String[] POSISI_TARGET = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
    public static final int MIN_PENGULANGAN = 5;
    public static final int PEMANASAN = 100;

    /**
     * Alias tanpa parameter agar tetap cocok dengan pemanggilan jalankanEksperimen().
     */
    public static List<ResultAnalyzer.SearchingRow> jalankanEksperimen() {
        return runAllExperiments(MIN_PENGULANGAN);
    }

    /**
     * Menjalankan eksperimen Fibonacci Search dan Interpolation Search
     * untuk 4 ukuran x 4 posisi target x 2 algoritma = 32 skenario.
     */
    public static List<ResultAnalyzer.SearchingRow> runAllExperiments(int repetitions) {
        if (repetitions < MIN_PENGULANGAN) {
            throw new IllegalArgumentException(
                    "Jumlah pengulangan minimal " + MIN_PENGULANGAN + ", diterima: " + repetitions
            );
        }

        // Pemanasan JVM agar pengukuran waktu pencarian dalam nanodetik lebih stabil
        pemanasan();

        List<ResultAnalyzer.SearchingRow> hasil = new ArrayList<>();
        FibonacciSearch fibSearcher = new FibonacciSearch();

        for (int n : UKURAN_DATA) {
            // Pengurutan dilakukan sebelum pengukuran waktu pencarian dimulai
            int[] data = DataGenerator.buatAscending(n);
            int[] targets = DataGenerator.buatTarget(data);

            for (int t = 0; t < POSISI_TARGET.length; t++) {
                String posisi = POSISI_TARGET[t];
                int target = targets[t];
                boolean seharusnyaKetemu = (t < 3);

                // 1. Fibonacci Search (memanggil FibonacciSearch.java milik Muaz)
                long[] waktuFib = new long[repetitions];
                long[] bandingFib = new long[repetitions];
                int indeksFib = -1;

                for (int r = 0; r < repetitions; r++) {
                    long mulai = System.nanoTime();
                    indeksFib = fibSearcher.search(data, target);
                    long selesai = System.nanoTime();

                    waktuFib[r] = selesai - mulai;
                    bandingFib[r] = fibSearcher.getJumlahPerbandingan();
                }

                cekValiditas("Fibonacci Search", n, posisi, data, target, indeksFib, seharusnyaKetemu);

                hasil.add(new ResultAnalyzer.SearchingRow(
                        "Fibonacci Search",
                        n,
                        posisi,
                        target,
                        indeksFib,
                        ResultAnalyzer.hitungRataRata(waktuFib),
                        ResultAnalyzer.hitungRataRata(bandingFib),
                        repetitions
                ));

                // 2. Interpolation Search (memanggil InterpolationSearch.java milik Alim)
                long[] waktuInterp = new long[repetitions];
                long[] bandingInterp = new long[repetitions];
                int indeksInterp = -1;

                for (int r = 0; r < repetitions; r++) {
                    InterpolationSearch.SearchResult res = InterpolationSearch.search(data, target);
                    indeksInterp = res.index;
                    waktuInterp[r] = res.executionTimeNs;
                    bandingInterp[r] = res.comparisons;
                }

                cekValiditas("Interpolation Search", n, posisi, data, target, indeksInterp, seharusnyaKetemu);

                hasil.add(new ResultAnalyzer.SearchingRow(
                        "Interpolation Search",
                        n,
                        posisi,
                        target,
                        indeksInterp,
                        ResultAnalyzer.hitungRataRata(waktuInterp),
                        ResultAnalyzer.hitungRataRata(bandingInterp),
                        repetitions
                ));
            }
        }

        return hasil;
    }

    private static void pemanasan() {
        int[] data = DataGenerator.buatAscending(1000);
        int[] targets = DataGenerator.buatTarget(data);
        FibonacciSearch fib = new FibonacciSearch();

        for (int i = 0; i < PEMANASAN; i++) {
            for (int target : targets) {
                fib.search(data, target);
                InterpolationSearch.search(data, target);
            }
        }
    }

    private static void cekValiditas(
            String algoritma,
            int ukuran,
            String posisi,
            int[] data,
            int target,
            int indeks,
            boolean seharusnyaKetemu
    ) {
        boolean valid = seharusnyaKetemu
                ? (indeks >= 0 && indeks < data.length && data[indeks] == target)
                : (indeks == -1);

        if (!valid) {
            System.err.println("[PERINGATAN] Hasil tidak valid pada " + algoritma
                    + " (n=" + ukuran + ", " + posisi + ", target=" + target
                    + ", indeks=" + indeks + ")");
        }
    }

    // Uji mandiri 32 skenario Searching tanpa menulis CSV final
    public static void main(String[] args) {
        List<ResultAnalyzer.SearchingRow> hasil = jalankanEksperimen();
        ResultAnalyzer.cetakTabelSearching(hasil);
        System.out.println("\nTotal skenario selesai: " + hasil.size() + " skenario.");
    }
}
