package Patterns;

import java.util.Scanner;
public class palindromic_pattern {
    public static void pattern(int line) {
        // outer loop
        for (int i=1;i<=line;i++) {
            // spaces
            for (int j=1;j<=line-i;j++) {
                System.out.print(" ");
            }
            // descending
            for (int k=i;k>=1;k--) {
                System.out.print(k);
            }
            // ascending
            for (int j=2;j<=i;j++) {
                System.out.print(j);
            }System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int line = sc.nextInt();
        pattern(line);
    }
}
