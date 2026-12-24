import java.util.Scanner;
public class palindromePractise {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int rev=0;
    int rem = 0;
    int copy = n;
    while(n > 0){
        rev = n % 10;
        rem = (10 * rem) + rev;
        n = n/ 10;
    }
    if(rem == copy){
        System.out.print("Palindrome");
    }
    else{
        System.out.print("Not Palindrome");
    }
}    
}
