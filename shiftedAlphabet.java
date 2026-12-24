import java.util.Scanner;
public class shiftedAlphabet {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    int rows = sc.nextInt();
    System.out.println("Enter number of column: ");
    int cols = sc.nextInt();
    for(int i = 1; i <= rows; i++){
        for(int j = 1; j <= cols; j++){
            char ch = (char)('A' + i +  j - 2) ;
            System.out.print(ch + " ");
        }
        System.out.println();
    }
}    
}
