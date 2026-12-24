import java.util.Scanner;
public class Twodigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int TensDigit, OnesDigit, Sum, Difference, Product, Reverse;
        int num = sc.nextInt();
        TensDigit = num/10;
        OnesDigit = num % 10;
        Sum = OnesDigit + TensDigit;
        Difference = TensDigit - OnesDigit;
        Product = TensDigit * OnesDigit;
        System.out.println("Reverse =" + OnesDigit+TensDigit);
        System.out.println("Tens Digit = " + TensDigit);
        System.out.println("Ones Digit = " + OnesDigit);
        System.out.println("Sum of Digits = " + Sum);
        System.out.println("Difference of Digit = " + Difference);
        System.out.println("Product of Digit = " + Product);
        
        
    }
    
}
