import java.lang.Thread.State;
import java.util.Scanner;
public class Func_Qs //{
//     public static double avg(int num1, int num2, int num3) {
//         double total = (num1 + num2 + num3)/3;
//         return total;
//     } 
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num1 = sc.nextInt();
//         int num2 = sc.nextInt();
//         int num3 = sc.nextInt();
//         double total = avg(num1, num2, num3);
//         System.out.println(total);
//     }
// } // Ques 1.

// {
//     public static boolean even_odd(int num) {
//         if (num%2==0) {
//             return true;
//         }else {
//             return false;
//         } 
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         if (even_odd(num)) {
//             System.out.println(num + " is Even");
//         }
//         else {
//             System.out.println(num + " is Odd");
//         }
//     }
// } // Ques 2.

// {
//     public static void palindrome(int num) {
//         int myNum = num;
//         int reverse = 0;
//         while (num!=0) {
//             int ld = num%10;
//             reverse = (reverse*10)+ld;
//             num = num/10;
//         } if (reverse == myNum) {
//             System.out.println(myNum + " is Palindrome");
//         } else {
//             System.out.println(myNum + " is not Palindrome");
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         palindrome(num);
//     }
// } // Ques 3.

{
    public static int int_sum(int num) {
        int sum = 0;
        while (num>0) {
            int ld = num%10;
            sum = sum+ld;
            num = num/10;
        } return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = int_sum(num);
        System.out.println("Sum of the digits in an integer is " + sum );
    }
} // Ques 5.


