import java.util.Scanner;

public class courierChargeAndParcelCategoryCalculator {

    static Scanner sc = new Scanner(System.in);

    static double weight;
    static int zone, category;
    static double charge;

    static String destination, deliveryType;

    // 1. Parcel Entry
    static void parcelEntry() {

        System.out.println("===== COURIER PARCEL ENTRY =====");

        System.out.print("Enter parcel weight (in kg): ");
        weight = sc.nextDouble();

        while (weight <= 0) {
            System.out.print("Invalid weight! Enter again: ");
            weight = sc.nextDouble();
        }
    }

    // 2. Zone Selection
    static void zoneSelection() {

        System.out.println("\n===== SELECT DESTINATION ZONE =====");
        System.out.println("1. Local");
        System.out.println("2. Regional");
        System.out.println("3. National");
        System.out.println("4. International");

        System.out.print("Enter your zone choice: ");
        zone = sc.nextInt();

        while (zone < 1 || zone > 4) {
            System.out.print("Invalid choice! Enter again: ");
            zone = sc.nextInt();
        }
        switch (zone) {
            case 1:
                destination = "Local";
                break;
            case 2:
                destination = "Regional";
                break;
            case 3:
                destination = "National";
                break;
            case 4:
                destination = "International";
                break;
        }
    }

    // 3. Charge Calculation
    static void chargeCalculation() {

        System.out.println("\n===== SELECT DELIVERY CATEGORY =====");
        System.out.println("1. Standard Delivery");
        System.out.println("2. Express Delivery");

        System.out.print("Enter delivery category: ");
        category = sc.nextInt();

        while (category < 1 || category > 2) {
            System.out.print("Invalid choice! Enter again: ");
            category = sc.nextInt();
        }

        double weightCharge = 0;
        double zoneCharge = 0;
        double baseCharge = 0;

        // Weight-based charge
        if (weight <= 1) {
            weightCharge = 40;
        } else if (weight <= 5) {
            weightCharge = 40 + (weight - 1) * 20;
        } else {
            weightCharge = 120 + (weight - 5) * 30;
        }

        // Destination-based charge
        switch (zone) {
            case 1:
                zoneCharge = 20;
                break;
            case 2:
                zoneCharge = 50;
                break;
            case 3:
                zoneCharge = 100;
                break;
            case 4:
                zoneCharge = 300;
                break;
        }

        // Delivery category charge
        if (category == 1) {
            deliveryType = "Standard";
            baseCharge = 50;
        } else {
            deliveryType = "Express";
            baseCharge = 150;
        }

        charge = weightCharge + zoneCharge + baseCharge;
    }

    // 4. Receipt Generation
    static void receiptGeneration() {

        System.out.println("\n==================================");
        System.out.println("         COURIER RECEIPT");
        System.out.println("==================================");

        System.out.println("Parcel Weight     : " + weight + " kg");
        System.out.println("Destination Zone  : " + destination);
        System.out.println("Delivery Category : " + deliveryType);

        System.out.println("----------------------------------");
        System.out.println("Total Courier Charge: Rs. " + charge);

        System.out.println("==================================");
        System.out.println("          THANK YOU!");
        System.out.println("==================================");
    }

    // Main Method
    public static void main(String[] args) {

        parcelEntry();

        zoneSelection();

        chargeCalculation();

        receiptGeneration();

    }
}
