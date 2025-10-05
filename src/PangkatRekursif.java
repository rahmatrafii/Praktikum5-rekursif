public class PangkatRekursif {
    public static long hitungPangkat(int base, int exponent) {
        if (exponent == 0) {
            return 1;
        } else {
            return base * hitungPangkat(base, exponent - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("2^10 = " + hitungPangkat(2, 10));
        System.out.println("3^5 = " + hitungPangkat(3, 5));
        System.out.println("3^16 = " + hitungPangkat(3, 16));
    }
}