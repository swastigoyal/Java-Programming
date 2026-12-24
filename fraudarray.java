import java.util.Arrays;
import java.util.Scanner;
public class fraudarray {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i = 0 ; i < n; i++){
        arr[i] = sc.nextInt();
    }
    int[] copy = Arrays.copyOf(arr, n);

   for(int i = 0; i < n ; i++){
    if( i > 0 && copy[i] == copy[i - 1]){
        arr[i] = -1;
    }
   }
   for(int i = 0; i < n; i++){
    if( i> 0 && copy[i] == copy[i+1]){
        arr[i] = -1;
    }
   }
   for(int i = 0; i < n; i++){
    System.out.print(arr[i]+ " ");
   }
}    
}
