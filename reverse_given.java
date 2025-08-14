import java.util.Scanner;
public class reverse_given {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int last_digit = 0;
        int rev = 0;
        while (num>=1) {
            last_digit = num%10;
            rev = (rev*10) + last_digit;
            num = num/10;
        }System.out.print(rev);
    }
}
