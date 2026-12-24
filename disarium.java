import java.util.Scanner;
public class disarium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int count = 0;
        int sum = 0;
        int n = num;
        while(n > 0){
            count++;
            n = n / 10;
        }
        n = num;
        while(n > 0){
            int digit = n % 10;
            int power = 1;
            for(int i = 1; i <= count; i++){
                power = power * digit;
            }
            sum = sum + power;
            count--;
            n = n / 10;

        }
        if(sum == temp){
            System.out.println("Disarium Number");
        }
        else{
            System.out.println("Not a Disarium Number");
        }
        }
    }
