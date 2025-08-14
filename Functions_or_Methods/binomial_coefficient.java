import java.util.Scanner;
public class binomial_coefficient {
    public static int factorial(int n){
        int fact = 1;
        for (int i=1;i<=n;i++) {
            fact = fact*i;
        } return fact;
    }
    public static int bino_coeff(int n,int r) {
        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int n_r_fact = factorial(n-r);
        int bino_coeff = n_fact/(r_fact*(n_r_fact));
        return bino_coeff;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int bino_coeff = bino_coeff(n , r);
        System.out.println(bino_coeff);
    }
}
