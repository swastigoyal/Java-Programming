import java.util.Scanner;
public class array{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    int[] arr = new int[size];
    int minValue = arr[0];
    for(int i = 0; i < (size); i++){
        arr[i] = sc.nextInt();
    }

       for(int i = 1; i < size; i++){
        if(arr[i] < minValue){
            minValue = arr[i];
        }
                    System.out.println(minValue);
    
    //System.out.println("[" + arr[0] + " ," + arr[1]+ "]");
    }
    
    //int largest = 

}
}