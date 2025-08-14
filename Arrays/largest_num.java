package Arrays;

import java.util.Scanner;

public class largest_num {
    public static int largestNum(int num[]) {
        int largest = Integer.MIN_VALUE; // -infinity
        int smallest = Integer.MAX_VALUE; //+infinity
        for (int i=0;i<num.length;i++) {
            if (num[i] > largest) {
                largest = num[i];
            }
            if (num[i] < smallest) {
                smallest = num[i];
            }
        }
        System.out.println("Smallest value is :" + smallest);
        return largest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num[] = {1, 2, 6, 3, 5};
        System.out.println("Largest value is :" + largestNum(num));
    }
}
