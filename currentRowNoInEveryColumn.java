import java.util.Scanner;
public class currentRowNoInEveryColumn {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    int rows = sc.nextInt();
    System.out.println("Enter number of column: ");
    int cols = sc.nextInt();
    for(int i = 1; i <= rows; i++){
        for(int j = 1; j <= cols; j++){
            System.out.print(i + " ");
        }
        System.out.println();
    }
}    
}
