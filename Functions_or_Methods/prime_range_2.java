import java.util.Scanner;
public class prime_range_2 {
    public static boolean isPrime(int n) {
        boolean isPrime = true;
        for (int i=2;i<=Math.sqrt(n);i++) {
            if (n%i==0) {
                isPrime = false;
                break;
            }
        }return isPrime;
    }
    public static void prime_in_range(int n) {
        for (int i=2;i<=n;i++) {
            if (isPrime(i)){
                System.out.println(i+ " ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        prime_in_range(n);
    }
}
