import java.util.Scanner;
public class character__pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int line=1;line<=4;line++) {
            for (char ch='A';ch<='A'+line-1;ch++) {
                System.out.print(ch);
            }System.out.println();
        }
    }
}
