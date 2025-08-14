package Arrays;

import java.util.Scanner;

public class largest_num_input {
    public static int largestNum(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];
        for (int i=0;i<size;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Largest value is: " + largestNum(arr));
    }
}