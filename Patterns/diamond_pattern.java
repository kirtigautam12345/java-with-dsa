package Patterns;

import java.util.Scanner;
public class diamond_pattern {
    public static void pattern(int line) {
                   // My Code
                   
        // first half
        for (int i=1;i<=line;i++) {
            for (int j=1;j<=(line-i);j++) {
                System.out.print(" ");
            }
            for (int k=1;k<=i;k++) {
                System.out.print("*");
            }
            for (int l=1;l<=i-1;l++) {
                System.out.print("*");
            }System.out.println();
        }
        // second half
        for (int i=1;i<=line;i++) {
            for (int j=1;j<=(i-1);j++) {
                System.out.print(" ");
            }
            for (int k=1;k<=(line-i+1);k++) {
                System.out.print("*");
            }
            for (int l=1;l<=line-i;l++) {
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
                  // Apna College Code

//         // first half
//         for (int i=1;i<=line;i++) {
//             for (int j=1;j<=(line-i);j++) {
//                 System.out.print(" ");
//             }
//             for (int k=1;k<=(2*i)-1;k++) {
//                 System.out.print("*");
//             }System.out.println();
//         }
//         // second half
//         for (int i=4;i>=1;i--) {
//             for (int j=1;j<=(line-i);j++) {
//                 System.out.print(" ");
//             }
//             for (int k=1;k<=(2*i)-1;k++) {
//                 System.out.print("*");
//             }System.out.println();
//         }
