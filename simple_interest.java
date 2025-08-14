import java.util.Scanner;
public class simple_interest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        float r = sc.nextFloat();
        float t = sc.nextFloat();
        float si = (p*r*t)/100;
        System.out.println(si);

    }
}
