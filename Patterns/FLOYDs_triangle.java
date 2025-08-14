package Patterns;

import java.util.Scanner;
public class FLOYDs_triangle {
    public static void pattern(int line) {
        //outer loop
        int counter = 1;
        for (int i=1;i<=line;i++) {
            //inner loop - how many times will counter be printed
            for (int j=1;j<=i;j++) {
               System.out.print(counter + " "); 
               counter++;
            }System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int line = sc.nextInt();
        pattern(line);
    }
}
