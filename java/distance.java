import java.util.Scanner;
public class distance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double Meters, Centimeters, Milimeters, Miles;
        double Kilometers = sc.nextFloat(); 
        Meters = Kilometers * 1000;
        Centimeters = Kilometers * 100000;
        Milimeters = Kilometers * 1000000;
        Miles = Kilometers * 0.621;
        System.out.println("Meters = " + Meters);
        System.out.println("Centimeters = " + Centimeters);
        System.out.println("Milimeters = " + Milimeters);
        System.out.println("Miles = " + Miles);
    }
    
}
