import java.util.Arrays;
import java.util.Scanner;
public class secondHighest {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int highest = arr[size-1];
        int secondHigh = -1;
        for(int i = size-2;i >= 0; i--){
            if(arr[i] < highest){
                secondHigh = arr[i];
                break;
            }
        }
        System.out.println(secondHigh);
    }
}

