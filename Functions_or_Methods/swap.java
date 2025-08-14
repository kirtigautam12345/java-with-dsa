public class swap {
    public static void printSwap(int a,int b) {
        int temp = a;
        a =b;
        b = temp;
        System.out.println("a = " + a + " and " + "b = " + b);
    }
    public static void main(String[] args) {
        //swap
        int a = 5;
        int b= 10;
        printSwap(a,b);
    }
}
// (int a,int b) ki value (a,b) ki copy hoti h jise hum call by value kahte h.
