import java.util.Scanner;
public class sum {
    public static int calculateSum(int a,int b) { // (int a,int b) Parameters or formal parameters
        int sum= a+b;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = calculateSum(a,b); // (a,b) Arguements or actual parameters
        System.out.println("sum is " + sum);
    }
}
