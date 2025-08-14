package Arrays;

import java.util.Scanner;

public class reverse_array {
    public static void reverseArray(int num[]) {
        int first = 0, last = num.length-1;
        while (first<last) {
            int temp = num[last];
            num[last] = num[first];
            num[first] = temp;

            first ++;
            last --;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int num[] = new int[size];
        for (int i=0;i<size;i++) {
            num[i] = sc.nextInt();
        } 
        reverseArray(num);
        for (int i=0;i<=num.length-1;i++)
        {
            System.out.print(num[i] + " ");
        }
        System.out.println();   
    }
}
