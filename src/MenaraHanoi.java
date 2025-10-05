public class MenaraHanoi {

    /**
     * Method rekursif untuk memindahkan piringan pada Menara Hanoi.
     * Method ini memanggil dirinya sendiri sampai puzzle terselesaikan.
     *
     * @param n          Jumlah piringan yang akan dipindahkan.
     * @param source     Tiang asal (source).
     * @param auxiliary  Tiang bantu (auxiliary).
     * @param destination Tiang tujuan (destination).
     */
    public static void doMenara(int n, char source, char auxiliary, char destination) {
        // Base Case: Kondisi berhenti. Jika hanya tersisa satu piringan,
        // langsung pindahkan dari tiang asal ke tiang tujuan.
        if (n == 1) {
            System.out.println("Pindahkan piringan 1 dari " + source + " ke " + destination);
            return; // Hentikan eksekusi untuk pemanggilan ini
        }

        // Langkah Rekursif 1:
        // Pindahkan (n-1) piringan dari tiang ASAL ke tiang BANTU,
        // dengan menggunakan tiang TUJUAN sebagai perantara.
        doMenara(n - 1, source, destination, auxiliary);

        // Langkah 2:
        // Pindahkan piringan terbesar (ke-n) yang tersisa di tiang ASAL ke tiang TUJUAN.
        System.out.println("Pindahkan piringan " + n + " dari " + source + " ke " + destination);

        // Langkah Rekursif 3:
        // Pindahkan (n-1) piringan yang tadi berada di tiang BANTU ke tiang TUJUAN,
        // dengan menggunakan tiang ASAL sebagai perantara.
        doMenara(n - 1, auxiliary, source, destination);
    }

    /**
     * Method main() sebagai titik awal program.
     * Method ini berisi pemanggilan fungsi rekursif dari method doMenara().
     */
    public static void main(String[] args) {
        // Tentukan jumlah piringan. Anda bisa mengubah angka ini.
        int jumlahPiringan = 3;

        System.out.println("Langkah-langkah penyelesaian Menara Hanoi dengan " + jumlahPiringan + " piringan:");
        System.out.println("=========================================================");

        // Memulai proses rekursif untuk memindahkan piringan
        // dari tiang 'A' (source) ke tiang 'C' (destination)
        // menggunakan tiang 'B' (auxiliary).
        doMenara(jumlahPiringan, 'A', 'B', 'C');
    }
}