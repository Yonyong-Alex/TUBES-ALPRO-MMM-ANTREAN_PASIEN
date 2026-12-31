import java.util.ArrayList;
import java.util.List;

public class SortingExperiment {

    public static final int[] UKURAN_DATA = {100, 1000, 5000, 10000};
    public static final String[] KONDISI_DATA = {"Random", "Ascending", "Descending"};
    public static final int MIN_PENGULANGAN = 5;
    public static final int PEMANASAN = 5;

    /**
     * Menjalankan seluruh kombinasi ukuran (4) x kondisi (3) x algoritma (2) = 24 skenario
     * dengan minimal 5 pengulangan per skenario.
     */
    public static List<ResultAnalyzer.SortingRow> runAllExperiments(int repetitions) {
        if (repetitions < MIN_PENGULANGAN) {
            throw new IllegalArgumentException(
                    "Jumlah pengulangan minimal " + MIN_PENGULANGAN + ", diterima: " + repetitions
            );
        }

        // Pemanasan agar JIT compiler JVM optimal sebelum pencatatan waktu
        pemanasan();

        List<ResultAnalyzer.SortingRow> semuaHasil = new ArrayList<>();

        for (int ukuran : UKURAN_DATA) {
            for (String kondisi : KONDISI_DATA) {
                int[] dataAwal = buatDataset(ukuran, kondisi);

                semuaHasil.add(ujiInsertionSort(dataAwal, ukuran, kondisi, repetitions));
                semuaHasil.add(ujiQuickSort(dataAwal, ukuran, kondisi, repetitions));
            }
        }

        return semuaHasil;
    }

    // Kedua algoritma dijalankan dulu tanpa dicatat agar JVM sudah optimal
    private static void pemanasan() {
        for (int i = 0; i < PEMANASAN; i++) {
            for (String kondisi : KONDISI_DATA) {
                int[] data = buatDataset(1000, kondisi);
                InsertionSort.sort(DataGenerator.salin(data));
                QuickSort.sort(DataGenerator.salin(data));
            }
        }
    }

    private static int[] buatDataset(int ukuran, String kondisi) {
        switch (kondisi) {
            case "Random":
                return DataGenerator.buatRandom(ukuran);
            case "Ascending":
                return DataGenerator.buatAscending(ukuran);
            case "Descending":
                return DataGenerator.buatDescending(ukuran);
            default:
                throw new IllegalArgumentException("Kondisi data tidak dikenal: " + kondisi);
        }
    }

    private static ResultAnalyzer.SortingRow ujiInsertionSort(
            int[] dataAwal,
            int ukuran,
            String kondisi,
            int repetitions
    ) {
        long[] waktuRuns = new long[repetitions];
        long[] perbandinganRuns = new long[repetitions];
        boolean semuaValid = true;

        for (int r = 0; r < repetitions; r++) {
            // Salin dataset di luar timer agar setiap run mulai dari kondisi awal yang sama
            int[] salinan = DataGenerator.salin(dataAwal);

            InsertionSort.Result hasil = InsertionSort.sort(salinan);
            waktuRuns[r] = hasil.executionTimeNs;
            perbandinganRuns[r] = hasil.comparisons;

            // Verifikasi urutan di luar timer agar tidak menambah durasi pengukuran
            if (!InsertionSort.isSortedAscending(salinan)) {
                semuaValid = false;
            }
        }

        double rataWaktu = ResultAnalyzer.hitungRataRata(waktuRuns);
        double rataPerbandingan = ResultAnalyzer.hitungRataRata(perbandinganRuns);

        return new ResultAnalyzer.SortingRow(
                "Insertion Sort",
                ukuran,
                kondisi,
                rataWaktu,
                rataPerbandingan,
                repetitions,
                semuaValid
        );
    }

    private static ResultAnalyzer.SortingRow ujiQuickSort(
            int[] dataAwal,
            int ukuran,
            String kondisi,
            int repetitions
    ) {
        long[] waktuRuns = new long[repetitions];
        long[] perbandinganRuns = new long[repetitions];
        boolean semuaValid = true;

        for (int r = 0; r < repetitions; r++) {
            int[] salinan = DataGenerator.salin(dataAwal);

            QuickSort.Result hasil = QuickSort.sort(salinan);
            waktuRuns[r] = hasil.executionTimeNs;
            perbandinganRuns[r] = hasil.comparisons;

            if (!InsertionSort.isSortedAscending(salinan)) {
                semuaValid = false;
            }
        }

        return new ResultAnalyzer.SortingRow(
                "Quick Sort",
                ukuran,
                kondisi,
                ResultAnalyzer.hitungRataRata(waktuRuns),
                ResultAnalyzer.hitungRataRata(perbandinganRuns),
                repetitions,
                semuaValid
        );
    }

    // Uji mandiri 24 skenario Sorting tanpa menulis CSV final
    public static void main(String[] args) {
        List<ResultAnalyzer.SortingRow> hasil = runAllExperiments(MIN_PENGULANGAN);
        ResultAnalyzer.cetakTabelSorting(hasil);
        System.out.println("\nTotal skenario selesai: " + hasil.size() + " skenario.");
    }
}
