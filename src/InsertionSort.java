public class InsertionSort {

    /**
     * Menyimpan hasil pengukuran algoritma sorting sesuai kontrak tim.
     */
    public static class Result {
        public final long comparisons;
        public final long executionTimeNs;

        public Result(long comparisons, long executionTimeNs) {
            this.comparisons = comparisons;
            this.executionTimeNs = executionTimeNs;
        }
    }

    /**
     * Mengurutkan array int[] secara ascending (in-place) menggunakan Insertion Sort.
     * Pemanggil wajib mengirim salinan array apabila data asli masih dibutuhkan.
     */
    public static Result sort(int[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Array data tidak boleh null.");
        }

        long comparisons = 0;
        long startTime = System.nanoTime();

        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++; // Membandingkan dua elemen: data[j] dengan key
                if (data[j] > key) {
                    data[j + 1] = data[j]; // Geser elemen lebih besar ke kanan
                    j--;
                } else {
                    break; // Posisi sisip sudah ditemukan
                }
            }
            data[j + 1] = key; // Sisipkan key ke posisi yang tepat
        }

        long endTime = System.nanoTime();
        long executionTimeNs = endTime - startTime;

        return new Result(comparisons, executionTimeNs);
    }

    /**
     * Mengecek apakah seluruh elemen array sudah terurut ascending.
     */
    public static boolean isSortedAscending(int[] data) {
        if (data == null) {
            return false;
        }
        for (int i = 1; i < data.length; i++) {
            if (data[i] < data[i - 1]) {
                return false;
            }
        }
        return true;
    }

    private static void printSample(int[] data, int maxCount) {
        int limit = Math.min(data.length, maxCount);
        for (int i = 0; i < limit; i++) {
            System.out.print(data[i] + " ");
        }
        if (data.length > maxCount) {
            System.out.print("... (" + data.length + " elemen total)");
        }
        System.out.println();
    }

    // Pengujian mandiri InsertionSort
    public static void main(String[] args) {
        // 1. Uji dengan contoh kecil dari PDF panduan
        int[] contoh = {35, 12, 48, 7, 26, 19, 41};
        System.out.println("=== UJI CONTOH PDF ===");
        System.out.print("Sebelum sorting : ");
        printSample(contoh, 20);

        Result hasilContoh = sort(contoh);

        System.out.print("Sesudah sorting : ");
        printSample(contoh, 20);
        System.out.println("Terurut benar?  : " + isSortedAscending(contoh));
        System.out.println("Perbandingan    : " + hasilContoh.comparisons);
        System.out.println("Waktu eksekusi  : " + hasilContoh.executionTimeNs + " ns");

        // 2. Uji dengan data studi kasus Antrean Pasien (100 elemen)
        int[] random100 = DataGenerator.buatRandom(100);
        int[] asc100 = DataGenerator.buatAscending(100);
        int[] desc100 = DataGenerator.buatDescending(100);

        System.out.println("\n=== UJI DATA ANTREAN PASIEN (100 ELEMEN) ===");
        System.out.print("Random sebelum (20 awal) : ");
        printSample(random100, 20);

        int[] salinanRandom = DataGenerator.salin(random100);
        Result hasilRandom = sort(salinanRandom);

        System.out.print("Random sesudah (20 awal) : ");
        printSample(salinanRandom, 20);
        System.out.println("Random terurut? : " + isSortedAscending(salinanRandom)
                + " | Perbandingan: " + hasilRandom.comparisons
                + " | Waktu: " + hasilRandom.executionTimeNs + " ns");

        int[] salinanAsc = DataGenerator.salin(asc100);
        Result hasilAsc = sort(salinanAsc);
        System.out.println("Asc    terurut? : " + isSortedAscending(salinanAsc)
                + " | Perbandingan: " + hasilAsc.comparisons
                + " | Waktu: " + hasilAsc.executionTimeNs + " ns");

        int[] salinanDesc = DataGenerator.salin(desc100);
        Result hasilDesc = sort(salinanDesc);
        System.out.println("Desc   terurut? : " + isSortedAscending(salinanDesc)
                + " | Perbandingan: " + hasilDesc.comparisons
                + " | Waktu: " + hasilDesc.executionTimeNs + " ns");
    }
}