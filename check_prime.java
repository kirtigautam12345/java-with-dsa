import java.util.Scanner;
public class check_prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int div = 2;
        while (div<num) {
            if (num%div==0) {
                System.out.println(num + " is not Prime");
                break;
            }
            else {
                div=div+1; 
            }
        }
        if (div==num) {
        System.out.println(num + " is Prime");
        }
    }
}

