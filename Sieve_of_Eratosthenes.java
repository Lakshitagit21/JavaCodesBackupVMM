
import java.util.Arrays;

public class Sieve_of_Eratosthenes {

    public static void main(String[] args) {
        int n = 100000000;
        System.out.println("count = " + allPrimes(n));

    }

    static int allPrimes(int n) {
        int a[] = new int[n + 1];

        for (int i = 0; i < a.length; i++) {
            a[i] = i;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (a[i] != 0) {
                for (int j = i; j <= n / i; j++) {
                    a[i * j] = 0;
                }
            }
        }
        //System.out.println(Arrays.toString(a));
        int count = 0;
        for ( int i = 2; i <= n; i++) {
            if (a[i] != 0) {
                count++;
            }
        }

        return count;
    }
}
