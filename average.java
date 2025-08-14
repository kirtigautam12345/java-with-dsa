import java.util.Scanner;
public class average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0;
        int cal=0;
        while (cal<25) {
            int score = sc.nextInt();
            sum=sum+score;
            cal=cal+1;
        }
        float avg = (float)sum/25;
        System.out.println(avg);
    } 
}
