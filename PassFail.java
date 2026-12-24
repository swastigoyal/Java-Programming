import java.util.Scanner;
public class PassFail {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int sub1 = sc.nextInt();
    int sub2 = sc.nextInt();
    int sub3 = sc.nextInt();
    if (sub1 >= 33 && sub2 >= 33 && sub3 >= 33) {
        System.out.println("PASSED");
    }
   else {
    System.out.println("FAILED");
 }
}
}