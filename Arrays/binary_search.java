package Arrays;

import java.util.Scanner;

public class binary_search {
    public static int binarySearch(int num[], int key) {
        int start = 0, end = num.length-1;
        while (start <= end) {
            int mid = (start+end) / 2;

            //Comparison
            if (num[mid] == key) {
                return mid;
            }
            if (num[mid] < key) {
                start = mid+1;
                //Right hand side
            }
            else {
                end = mid-1;
                //Left hand side
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num[] = {1, 4, 6, 7, 9, 12, 15};
        int key = sc .nextInt();
        System.out.print("Index of key " + key + " is " + binarySearch(num, key));
    }
}
