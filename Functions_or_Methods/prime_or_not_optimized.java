import java.util.Scanner;
public class prime_or_not_optimized {
    public static boolean isPrime(int n) {
        boolean isPrime = true;
        for (int i=2;i<=Math.sqrt(n);i++) {
            if (n%i==0) {
                isPrime = false;
                break;
            }
        }return isPrime;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isPrime(n));
    }
}
