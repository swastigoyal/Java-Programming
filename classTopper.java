import java.util.Arrays;
import java.util.Scanner;
public class classTopper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] marks = new int[n];
        for(int i = 0; i < n; i++){
            marks[i] = sc.nextInt();
        }
        Arrays.sort(marks);
        int maxMarks = marks[n-1];
        int minMarks = marks[0];
        int totalMarks = 0;
        for(int i = 0; i < n; i++){
             totalMarks = marks[i] + totalMarks;
        }
        int avgMarks = totalMarks / n;
        int count = 0;
        for(int i = 0; i< n; i++){
            if(marks[i] > avgMarks){
                count++;
            }
        }
        System.out.print(maxMarks + " " + minMarks + " " + count);
    }
}
