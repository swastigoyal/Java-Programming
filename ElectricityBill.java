import java.util.Scanner;
public class ElectricityBill {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int units = sc.nextInt();
    if (units >= 0 && units <= 100) {
        System.out.println("Low Consumption");
    }
    else if (units >= 101 && units <= 200) {
        System.out.println("Medium Consumption");
    }
    else {
        System.out.println("High Consumption");
    }

}    
}
