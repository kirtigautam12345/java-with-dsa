import java.util.Scanner;
public class prime_or_not {
    public static void prime(int n) {
        int val = 2;
        for (int i=2;i<=n-1;i++) {
            if (n%i==0) {
                System.out.println("Not prime");
                break;
            }
            else {
                val++;
            }
        }
        if (val==n){
            System.out.println("Prime");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        prime(n);
    }
}
