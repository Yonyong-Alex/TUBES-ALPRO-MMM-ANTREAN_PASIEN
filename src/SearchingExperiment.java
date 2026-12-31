import java.util.ArrayList;
import java.util.List;

public class SearchingExperiment {

    private static final int[] UKURAN_DATA = {100, 1000, 5000, 10000};
    private static final int PENGULANGAN = 5;

    /**
     * Menjalankan eksperimen Fibonacci Search dan Interpolation Search
     * serta mengembalikan daftar ResultAnalyzer.SearchingRow.
     * Dapat langsung dipanggil dari Main.java untuk ekspor CSV serentak.
     */
    public static List<ResultAnalyzer.SearchingRow> jalankanEksperimen() {
        List<ResultAnalyzer.SearchingRow> hasil = new ArrayList<>();

        for (int n : UKURAN_DATA) {
            int[] data = buatDataTerurut(n);

            String[] posisiLabels = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
            int[] targets = {
                data[0],          // Awal
                data[n / 2],      // Tengah
                data[n - 1],      // Akhir
                -1                // Tidak ditemukan (di luar rentang 0, 2, 4, ...)
            };

            for (int t = 0; t < targets.length; t++) {
                String posisi = posisiLabels[t];
                int target = targets[t];

                // 1. Fibonacci Search
                long[] waktuFib = new long[PENGULANGAN];
                long[] bandingFib = new long[PENGULANGAN];
                int indeksFib = -1;

                for (int r = 0; r < PENGULANGAN; r++) {
                    InterpolationSearch.SearchResult res = fibonacciSearch(data, target);
                    indeksFib = res.index;
                    waktuFib[r] = res.executionTimeNs;
                    bandingFib[r] = res.comparisons;
                }

                hasil.add(new ResultAnalyzer.SearchingRow(
                        "Fibonacci Search",
                        n,
                        posisi,
                        target,
                        indeksFib,
                        ResultAnalyzer.hitungRataRata(waktuFib),
                        ResultAnalyzer.hitungRataRata(bandingFib),
                        PENGULANGAN
                ));

                // 2. Interpolation Search
                long[] waktuInterp = new long[PENGULANGAN];
                long[] bandingInterp = new long[PENGULANGAN];
                int indeksInterp = -1;

                for (int r = 0; r < PENGULANGAN; r++) {
                    InterpolationSearch.SearchResult res = InterpolationSearch.search(data, target);
                    indeksInterp = res.index;
                    waktuInterp[r] = res.executionTimeNs;
                    bandingInterp[r] = res.comparisons;
                }

                hasil.add(new ResultAnalyzer.SearchingRow(
                        "Interpolation Search",
                        n,
                        posisi,
                        target,
                        indeksInterp,
                        ResultAnalyzer.hitungRataRata(waktuInterp),
                        ResultAnalyzer.hitungRataRata(bandingInterp),
                        PENGULANGAN
                ));
            }
        }

        return hasil;
    }

    private static int[] buatDataTerurut(int n) {
        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            data[i] = i * 2;
        }
        return data;
    }

    private static InterpolationSearch.SearchResult fibonacciSearch(int[] arr, int target) {
        int n = arr.length;
        int fibM2 = 0;
        int fibM1 = 1;
        int fibM = fibM2 + fibM1;
        long comparisons = 0;

        long startTime = System.nanoTime();

        while (fibM < n) {
            fibM2 = fibM1;
            fibM1 = fibM;
            fibM = fibM2 + fibM1;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibM2, n - 1);

            comparisons++;
            if (arr[i] < target) {
                fibM = fibM1;
                fibM1 = fibM2;
                fibM2 = fibM - fibM1;
                offset = i;
            } else {
                comparisons++;
                if (arr[i] > target) {
                    fibM = fibM2;
                    fibM1 = fibM1 - fibM2;
                    fibM2 = fibM - fibM1;
                } else {
                    long endTime = System.nanoTime();
                    return new InterpolationSearch.SearchResult(i, comparisons, endTime - startTime);
                }
            }
        }

        if (fibM1 == 1 && offset + 1 < n) {
            comparisons++;
            if (arr[offset + 1] == target) {
                long endTime = System.nanoTime();
                return new InterpolationSearch.SearchResult(offset + 1, comparisons, endTime - startTime);
            }
        }

        long endTime = System.nanoTime();
        return new InterpolationSearch.SearchResult(-1, comparisons, endTime - startTime);
    }

    // Uji mandiri tanpa ekspor CSV
    public static void main(String[] args) {
        List<ResultAnalyzer.SearchingRow> hasil = jalankanEksperimen();
        ResultAnalyzer.cetakTabelSearching(hasil);
    }
}