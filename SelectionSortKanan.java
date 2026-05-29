public class SelectionSortKanan {
    public static void main(String[] args) {
        // Deklarasi array awal sesuai soal
        int[] data = {27, 80, 8, 46, 16, 12, 50};
        int n = data.length;

        // Proses Selection Sort dari Kanan ke Kiri (Mencari Nilai Maksimal)
        // Loop bergerak mundur dari indeks terakhir (n-1) hingga indeks 1
        for (int i = n - 1; i > 0; i--) {
            int maxIdx = i; // Asumsi nilai terbesar ada di indeks target (paling kanan)

            // Cari nilai maksimal dari indeks 0 sampai sebelum indeks i
            for (int j = 0; j < i; j++) {
                if (data[j] > data[maxIdx]) {
                    maxIdx = j; // Update indeks nilai terbesar
                }
            }

            // Tukar nilai maksimal yang ditemukan ke posisi kanan (indeks i)
            int temp = data[maxIdx];
            data[maxIdx] = data[i];
            data[i] = temp;
        }

        // Menampilkan deret data setelah diurutkan
        System.out.print("Deret data setelah diurutkan (Ascending dari Kanan): ");
        for (int i = 0; i < n; i++) {
            System.out.print(data[i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
