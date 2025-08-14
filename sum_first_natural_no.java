import java.util.Scanner;
public class sum_first_natural_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int val = 1;
        while (val<=n) {
            sum=sum+val;
            val=val+1;
        }
        System.out.println(sum);
    }
}
