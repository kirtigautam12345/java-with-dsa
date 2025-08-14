import java.util.Scanner;
public class even_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 10;
        while (num<100) {
            if (num%2==0) {
                System.out.println(num);
            }num=num+1;
        }
    }
}