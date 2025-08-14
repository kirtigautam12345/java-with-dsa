import java.util.Scanner;
public class cost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float pencil = sc.nextFloat();
        float pen = sc.nextFloat();
        float eraser = sc.nextFloat();
        float total = pencil+pen+eraser;
        System.out.println(total);
        float newtotal = (0.18f*total)+total;
        System.out.println(newtotal);
    }
}
