import java.util.Scanner;
public class prime_range_1 {
    public static void Prime(int n) {
        for (int i=2;i<=n;i++) {
            int val = 0;
            for (int j=2;j<i;j++) {
                if (i%j==0) {
                    val++;
                }
            } if (val==0) {
                System.out.print(i+ " ");
            }
        }System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Prime(n);
    }
}
