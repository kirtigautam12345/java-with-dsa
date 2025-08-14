import java.util.Scanner;
public class character_pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch='A';
        for (int line=1;line<=4;line++) {
            for (int alpha=1;alpha<=line;alpha++) {
                System.out.print(ch);
                ch++;
            }System.out.println();
        }
    }
}
