import java.util.Scanner;
public class dailyStepGoal {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int goal = sc.nextInt();
    int[] arr = new int[n];
    for(int i = 0; i < n; i++){
        arr[i] = sc.nextInt();
    }
       int totalSteps= 0;
       for(int i = 0 ; i < n ; i++){
        totalSteps = arr[i] + totalSteps;
       } 
       
       int count = 0;
       for(int i = 0; i < n; i++){
        if(arr[i] >= goal){
            count++;
        }
       }
    System.out.print(totalSteps + " " + count);
}    
}
