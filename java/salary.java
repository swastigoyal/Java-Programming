import java.util.Scanner;
public class salary{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int HRA, DA, GrossSalary, PFdeduction, NetSalary;
        int basicSalary = sc.nextInt();
        int hraPercentage = sc.nextInt();
        int daPercentage = sc.nextInt();
        int pfPercentage = sc.nextInt();
        HRA = (basicSalary * hraPercentage) / 100;
        DA = (basicSalary * daPercentage) / 100;
        GrossSalary = basicSalary + HRA + DA;
        PFdeduction = (basicSalary * pfPercentage) / 100;
        NetSalary = GrossSalary - PFdeduction;
        System.out.println("HRA = " + HRA);
        System.out.println("DA = " +  DA);
        System.out.println("Gross Salary = " +  GrossSalary);
        System.out.println("PF Deduction = " + PFdeduction);
        System.out.println("Net Salary = " + NetSalary);

    

    }
}