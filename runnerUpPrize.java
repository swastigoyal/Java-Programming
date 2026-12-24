import java.util.Arrays;
import java.util.Scanner;
public class runnerUpPrize {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int highest = arr[n-1];
        int secondHigh = -1;
        for(int i = n-2; i >= 0; i--){
            if(arr[i] < highest){
                secondHigh = arr[i];
                break;
            }
            
        }
        System.out.print(secondHigh);
    }
}
