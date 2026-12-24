import java.util.Scanner;
public class Operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        double x, y;
        a = 15;
        b = 4;
        x = 15;
        y = 4;
        System.out.println("a/b = " + (a / b));
        System.out.println("x/y = " + (x/y) );
        System.out.println("a%b = " + (a % b));
        System.out.println("(a+b)*2 = " + ((a+b)*2));
        System.out.println("a+b*2 = " + (a+b*2));
        System.out.println("(a+b)/2.0 = " + ((a+b)/2.0));
        System.out.println("a++ + ++b = " + (a++ + ++b));
        System.out.println("--a + b-- = " + (--a + b--));
        System.out.println("a += b = " + (a += b));
        System.out.println("b *= 2 = " + (b *=2));


    }
    
}
