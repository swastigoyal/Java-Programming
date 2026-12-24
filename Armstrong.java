import java.util.Scanner;
public class Armstrong {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt(); 
    int sum = 0;
    int orig = n;
    while(n>0){
        int digit = n %10;
        sum = sum + (digit *digit*digit);
        n = n/10;
    }
    if(sum == orig) {
        System.out.print("Armstrong");
    }
    else {
        System.out.print("Not Armstrong");

    }
}   
}
