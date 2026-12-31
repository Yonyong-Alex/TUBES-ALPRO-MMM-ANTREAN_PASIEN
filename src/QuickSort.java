public class QuickSort {

    // Hasil satu kali pengurutan (pola sama dengan InsertionSort.Result)
    public static class Result {
        public final long comparisons;
        public final long executionTimeNs;

        public Result(long comparisons, long executionTimeNs) {
            this.comparisons = comparisons;
            this.executionTimeNs = executionTimeNs;
        }
    }

    // Menyimpan jumlah perbandingan elemen dengan pivot
    private static long jumlahPerbandingan;

    // Mengurutkan array secara langsung (in-place), ascending
    public static Result sort(int[] data) {
        jumlahPerbandingan = 0; // reset setiap pengujian

        // Timer hanya membungkus proses sorting
        long waktuMulai = System.nanoTime();
        quickSort(data, 0, data.length - 1);
        long waktuSelesai = System.nanoTime();

        return new Result(jumlahPerbandingan, waktuSelesai - waktuMulai);
    }

    private static void quickSort(int[] data, int low, int high) {
        if (low < high) {
            int p = partition(data, low, high);
            quickSort(data, low, p);       // bagian kiri
            quickSort(data, p + 1, high);  // bagian kanan
        }
    }

    // Partition skema Hoare dengan pivot elemen tengah
    private static int partition(int[] data, int low, int high) {
        int pivot = data[low + (high - low) / 2];
        int i = low - 1;
        int j = high + 1;

        while (true) {
            // Cari elemen kiri yang >= pivot
            do {
                i++;
                jumlahPerbandingan++;
            } while (data[i] < pivot);

            // Cari elemen kanan yang <= pivot
            do {
                j--;
                jumlahPerbandingan++;
            } while (data[j] > pivot);

            // Penunjuk bertemu atau bersilangan: selesai
            if (i >= j) {
                return j;
            }

            swap(data, i, j);
        }
    }

    private static void swap(int[] data, int a, int b) {
        int sementara = data[a];
        data[a] = data[b];
        data[b] = sementara;
    }
}