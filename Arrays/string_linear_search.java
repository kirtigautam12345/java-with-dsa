package Arrays;

import java.util.Scanner;

public class string_linear_search {
    public static int linearSearch(String fruits[], String key) {
        for (int i=0;i<fruits.length;i++) {
            if (fruits[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fruits[] = {"apple", "mango", "litchi", "guava", "pineapple"};
        String key = sc.nextLine();
        int index = linearSearch(fruits, key);

        if (index==-1) {
            System.out.println("Not Found");
        }
        else {
            System.out.println("Index at " + index);
        }
    }
}
