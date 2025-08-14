package Patterns;

import java.util.Scanner;
public class butterfly {
    public static void pattern(int line) {
        //upper half
        for (int i=1;i<=line;i++) {
            for (int j=1;j<=i;j++) {
                System.out.print("*");
            }
            for (int k=1;k<=2*(line-i);k++) {
                System.out.print(" ");
            }
            for (int l=1;l<=i;l++) {
                System.out.print("*");
            }System.out.println();
        } //lower half
        for (int i=1;i<=line;i++) {
            for (int j=1;j<=line-i+1;j++) {
                System.out.print("*");
            }
            for (int k=1;k<=i-1;k++) {
                System.out.print(" ");
            }
            for (int m=1;m<=i-1;m++) {
                System.out.print(" ");
            }
            for (int l=1;l<=line-i+1;l++) {
                System.out.print("*");
            }System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int line = sc.nextInt();
        pattern(line);
    }
}