import java.util.Scanner;
public class diwaliDiyas {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int count = 0;
    int label = 0;
    for(int i = 1; i <= n; i++){
        for(int j = 1; j <= i; j++){
            count = i + j;
            label = label + j; 
        }
    }
    System.out.println(count +" "+ label);
   } 
}
