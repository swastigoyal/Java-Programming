import java.util.Scanner;
public class evenDigitArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        
        for(int i = 0; i < arr.length; i++){
            arr[i ] = sc.nextInt();
        }
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            int num = arr[i];
            int digit = 0;
            while( num>0){
                num = num/10;
                digit++;
            }
            if(digit%2==0){
                count++;
            }
    }
    System.out.print(count);
}
}