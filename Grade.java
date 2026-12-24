import java.util.Scanner;
public class Grade {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    float per = sc.nextFloat();
    if (per >= 90 && per <= 100) {
        System.out.println("A");
    }
    else if (per >= 75 && per <= 89) {
        System.out.println("B");
    } 
    else if (per >= 60 && per <= 74)
        {
            System.out.println("C");
        }
        else if ( per >= 40 && per <= 59) {
            System.out.println("D");
        }
        else if ( per < 40) {
            System.out.println("F");
        }
    
    
}    
}
