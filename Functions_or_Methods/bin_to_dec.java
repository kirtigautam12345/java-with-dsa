import java.util.Scanner;
public class bin_to_dec {
    public static void binToDec(int binNum) {
        int myNum = binNum;
        int pow = 0;
        int dec = 0;
        while (binNum>0) {
            int ld = binNum%10;
            int sum = (ld*(int)Math.pow(2, pow));
            dec = dec+sum;
            pow++;
            binNum=binNum/10;
        }System.out.println("Decimal of "+ myNum+ " is "+ dec);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binNum = sc.nextInt();
        binToDec(binNum);
    }
}
