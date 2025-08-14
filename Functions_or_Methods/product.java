import java.util.Scanner;
public class product {
    public static int printProduct(int a,int b) {
        int pro = a*b;
        return pro;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int pro = printProduct(a, b);
        System.out.println("Product of " + a + " and " + b + " is " + pro);
    }
}
