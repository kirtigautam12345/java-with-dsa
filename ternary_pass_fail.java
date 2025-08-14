import java.util.Scanner;
public class ternary_pass_fail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        String status = marks>=33 ? "pass" : "fail" ; 
        System.out.println(status);
    }
}
