import java.util.Scanner;
public class function_overloading {
    public static int sum(int a, int b) {
        int sum_1 = a+b;
        return sum_1;
    }

    public static int sum(int a, int b, int c) {
        int sum_2 = a+b+c;
        return sum_2;
    } // using parameters(no. of parameters)

    public static int add(int a, int b) {
        int add_1 = a+b;
        return add_1;
    }

    public static float add(float a, float b) {
        float add_2 = a+b;
        return add_2;
    } // using data types(different data types)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int sum_1 = sum(a, b);
        System.out.println(sum_1);

        int sum_2 = sum(a, b, c);
        System.out.println(sum_2);

        int add_1 = add(a, b);
        System.out.println(add_1);

        float add_2 = add(a, b);
        System.out.println(add_2); 
    }
}
