import java.util.Scanner;
public class enter_num_break {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            int num = sc.nextInt();
            if (num%10==0) {
                System.out.println("Sorry! You can't input multiple of 10");
                break;
            }
            System.out.println(num);
        } while (true);
    }
}
