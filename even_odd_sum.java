import java.beans.EventHandler;
import java.util.Scanner;
public class even_odd_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int EvenSum = 0;
        int OddSum = 0;
        int choice;
        do {
            System.out.println("Enter the num");
            int num = sc.nextInt();

            if (num%2==0) {
                EvenSum += num;
            }
            else {
                OddSum += num;
            }

            System.out.println("If you want continue Press 1 or if you don't want to continue Press 0");
            choice = sc.nextInt();
        } while (choice==1);
        System.out.println(EvenSum);
        System.out.println(OddSum);
    }
}
