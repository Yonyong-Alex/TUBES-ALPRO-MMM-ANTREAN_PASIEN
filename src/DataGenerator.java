import java.util.Random;

public class DataGenerator {

    // Konfigurasi Kelompok 3 (Antrean Pasien)
    public static final int STUDI_KASUS = 3;
    public static final String NAMA_KASUS = "Antrean Pasien";
    public static final String ATRIBUT = "Nomor Antrean";
    public static final int JUMLAH_DATA_UTAMA = 10000;
    public static final int NILAI_MIN = 1;
    public static final int NILAI_MAKS = 10000;
    public static final long SEED = 42;

    // Data acak: potongan awal dari 10.000 data utama
    public static int[] buatRandom(int ukuran) {
        if (ukuran < 0 || ukuran > JUMLAH_DATA_UTAMA) {
            throw new IllegalArgumentException(
                    "Ukuran harus di antara 0 dan " + JUMLAH_DATA_UTAMA + ", diterima: " + ukuran
            );
        }

        Random rand = new Random(SEED);
        int[] utama = new int[JUMLAH_DATA_UTAMA];

        for (int i = 0; i < utama.length; i++) {
            utama[i] = NILAI_MIN + rand.nextInt(NILAI_MAKS - NILAI_MIN + 1);
        }

        int[] hasil = new int[ukuran];
        for (int i = 0; i < ukuran; i++) {
            hasil[i] = utama[i];
        }
        return hasil;
    }

    // Data yang sama dengan data acak, diurutkan kecil ke besar
    // Memakai helper internal agar mandiri & tidak bergantung pada QuickSort.java
    public static int[] buatAscending(int ukuran) {
        int[] data = buatRandom(ukuran);
        if (data.length > 1) {
            int[] temp = new int[data.length];
            mergeSortHelper(data, temp, 0, data.length - 1);
        }
        return data;
    }

    // Kebalikan dari data ascending
    public static int[] buatDescending(int ukuran) {
        int[] naik = buatAscending(ukuran);
        int[] turun = new int[ukuran];

        for (int i = 0; i < ukuran; i++) {
            turun[i] = naik[ukuran - 1 - i];
        }
        return turun;
    }

    // Target uji searching: {awal, tengah, akhir, tidak ditemukan}
    // Parameter data harus terurut ascending dan tidak kosong
    public static int[] buatTarget(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("Array data tidak boleh null atau kosong.");
        }

        int tengah = data.length / 2;

        return new int[]{
                data[0],
                data[tengah],
                data[data.length - 1],
                cariNilaiTidakAda(data, tengah)
        };
    }

    // Nilai terkecil di atas data[mulai] yang tidak ada di dalam array
    private static int cariNilaiTidakAda(int[] data, int mulai) {
        int kandidat = data[mulai] + 1;

        for (int i = mulai + 1; i < data.length; i++) {
            if (data[i] == kandidat) {
                kandidat++;
            }
        }
        return kandidat;
    }

    // Salinan array agar data asli tidak berubah saat diuji
    public static int[] salin(int[] asli) {
        if (asli == null) {
            throw new IllegalArgumentException("Array sumber tidak boleh null.");
        }

        int[] salinan = new int[asli.length];

        for (int i = 0; i < asli.length; i++) {
            salinan[i] = asli[i];
        }
        return salinan;
    }

    // Helper internal khusus menyiapkan dataset uji (tanpa library Arrays.sort)
    private static void mergeSortHelper(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortHelper(arr, temp, left, mid);
        mergeSortHelper(arr, temp, mid + 1, right);
        merge(arr, temp, left, mid, right);
    }

    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        for (int idx = left; idx <= right; idx++) {
            arr[idx] = temp[idx];
        }
    }

    // Pengujian mandiri DataGenerator sesuai panduan tugas besar
    public static void main(String[] args) {
        int[] data = buatRandom(JUMLAH_DATA_UTAMA);

        System.out.println("STUDI KASUS: " + NAMA_KASUS + " (Kode: " + STUDI_KASUS + ")");
        System.out.println("Atribut: " + ATRIBUT);
        System.out.println("Jumlah data: " + data.length);

        System.out.println("\n20 data pertama:");
        int batasTampil = Math.min(20, data.length);
        for (int i = 0; i < batasTampil; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();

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

        System.out.println("\nNilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);

        // Cek pembagian dataset sesuai ukuran eksperimen
        int[] data100 = buatRandom(100);
        int[] data1000 = buatRandom(1000);
        int[] data5000 = buatRandom(5000);
        int[] data10000 = buatRandom(10000);

        System.out.println("\nCek pembagian dataset:");
        System.out.println("data100   : " + data100.length + " elemen");
        System.out.println("data1000  : " + data1000.length + " elemen");
        System.out.println("data5000  : " + data5000.length + " elemen");
        System.out.println("data10000 : " + data10000.length + " elemen");

        // Cek kondisi ascending, descending, dan target searching pada data100
        int[] asc100 = buatAscending(100);
        int[] desc100 = buatDescending(100);
        int[] target100 = buatTarget(asc100);

        System.out.println("\nCek urutan data100:");
        System.out.println("Ascending  (awal..akhir): " + asc100[0] + " .. " + asc100[asc100.length - 1]);
        System.out.println("Descending (awal..akhir): " + desc100[0] + " .. " + desc100[desc100.length - 1]);

        System.out.println("\nCek target searching data100:");
        System.out.println("Target awal            : " + target100[0]);
        System.out.println("Target tengah          : " + target100[1]);
        System.out.println("Target akhir           : " + target100[2]);
        System.out.println("Target tidak ditemukan : " + target100[3]);
    }
}