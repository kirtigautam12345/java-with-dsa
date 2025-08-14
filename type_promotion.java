public class type_promotion {
    public static void main(String[] args) {
        // char a = 'a';
        // char b = 'b';
        // System.out.println((int)(a));
        // System.out.println((int)(b));
        // int c = b-a;
        // System.out.println(c);

        // byte a = 5;
        // short b = 25;
        // char c = 'c';
        // int i = a+b+c;
        // System.out.println(i);

        // int a = 10;
        // float b = 20.25f;
        // long c = 24;
        // double d = 30.34;
        // double ans = a+b+c+d;
        // System.out.println(ans);

        //wrong
        // byte b = 5;
        // byte a = b*2;
        // System.out.println(a);

        //right
        // byte b = 5;
        // byte a = (byte)(b*2);
        // System.out.println(a);
    }
}
