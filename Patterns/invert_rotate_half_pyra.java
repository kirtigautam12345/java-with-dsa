package Patterns;

import java.util.Scanner;
public class invert_rotate_half_pyra {
    public static void pattern(int line) {
        //outer loop (Rows)
        for (int i=1;i<=line;i++) {
            //space
            for (int j=1;j<=line-i;j++) {
                System.out.print(" ");  
            }
            for (int k=1;k<=i;k++) {
                    System.out.print("*");
                }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int line = sc.nextInt();
        pattern(line);
    }
}
