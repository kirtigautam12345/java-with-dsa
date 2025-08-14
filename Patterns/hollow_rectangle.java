package Patterns;

import java.util.Scanner;
public class hollow_rectangle {
    public static void pattern(int totRows, int totCols) {
        //outer loop (Rows)
        for (int i=1;i<=totRows;i++) {
            //inner loop (Columns)
            for (int j=1;j<=totCols;j++) {
                //cells-(i,j)
                if (i==1 || i==totRows || j==1 || j==totCols) {
                    //boundary cells
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totRows = sc.nextInt();
        int totCols = sc.nextInt();
        pattern(totRows, totCols);
    }
}
