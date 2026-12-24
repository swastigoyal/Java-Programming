import java.util.Scanner;
public class normalizationArr {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i = 0; i < n; i++){
        arr[i] = sc.nextInt();
        }
        int min = arr[0];
        int max = arr[0];
        for(int i = 0; i < n; i++){
            if(arr[i] < min){
                min = arr[i];
            }
            else if(arr[i] > max){
                max = arr[i];
            }
        }
        for(int i = 0; i < n ; i++){
            if(max == min){
                arr[i] = 0;
            }
            else{
                arr[i] = (arr[i] - min)*100/(max - min);
            }
        }
        for(int i = 0; i <n; i++){
        System.out.print(arr[i] + " ");
    }
}    
}
