import java.util.Scanner;
public class dec_to_bin {
    public static void decToBin(int decNum) {
        int myNum = decNum;
        int pow=0;
        int bin=0;
        while (decNum>0) {
            int rem = decNum%2;
            bin = bin+(rem*(int)Math.pow(10, pow));
            pow++;
            decNum=decNum/2;
        }System.out.println("Binary of "+ myNum + " is " + bin);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int decNum = sc.nextInt();
        decToBin(decNum);
    }
}
