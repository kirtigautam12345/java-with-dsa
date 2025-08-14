import java.util.Scanner;
public class print_100_Hello_World {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        // while loop

        int counter = 0;
        while (counter<num) {
            System.out.println("Hello World");
            counter ++;
        }

        // for loop

        // for (int counter = 0; counter<num; counter ++){
        //     System.out.println("Hello World");
        // }
        System.out.println("Printed " + num + " times Hello World");
    }   
}
