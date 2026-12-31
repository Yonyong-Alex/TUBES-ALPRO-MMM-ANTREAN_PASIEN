public class FibonacciSearch {

    // Jumlah evaluasi perbandingan antara elemen array dan target
    private int jumlahPerbandingan;

    public int getJumlahPerbandingan() {
        return jumlahPerbandingan;
    }

    // Data wajib terurut ascending. Hasil: indeks, atau -1 jika tidak ada
    public int search(int[] data, int target) {
        jumlahPerbandingan = 0; // reset setiap pencarian
        int n = data.length;

        if (n == 0) {
            return -1;
        }

        // 1. Cari bilangan Fibonacci terkecil yang >= n
        int fib2 = 0;
        int fib1 = 1;
        int fibM = fib2 + fib1;

        while (fibM < n) {
            fib2 = fib1;
            fib1 = fibM;
            fibM = fib2 + fib1;
        }

        // Indeks terakhir dari bagian kiri yang sudah dibuang
        int offset = -1;

        // 2. Persempit area pencarian
        while (fibM > 1) {
            int i = Math.min(offset + fib2, n - 1); // cegah keluar batas

            jumlahPerbandingan++;
            if (data[i] < target) {
                // Ke kanan: mundur 1 langkah Fibonacci
                fibM = fib1;
                fib1 = fib2;
                fib2 = fibM - fib1;
                offset = i;
            } else {
                jumlahPerbandingan++;
                if (data[i] > target) {
                    // Ke kiri: mundur 2 langkah Fibonacci
                    fibM = fib2;
                    fib1 = fib1 - fib2;
                    fib2 = fibM - fib1;
                } else {
                    return i; // ditemukan
                }
            }
        }

        // 3. Periksa satu elemen yang mungkin tersisa
        if (fib1 == 1 && offset + 1 < n) {
            jumlahPerbandingan++;
            if (data[offset + 1] == target) {
                return offset + 1;
            }
        }

        return -1;
    }
}