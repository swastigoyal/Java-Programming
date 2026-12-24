import java.util.Scanner;
public class cloudBilling {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
     long c = sc.nextLong();
     long s = sc.nextLong();
     long d = sc.nextLong();
     long l = sc.nextLong();
     double comp = 0;
     double storage = 0;
     double transfer = 0;
     double loyalty = 0;
     if(c <= 100){
        comp = c * 0.10;
     }
     else if(c <= 500){
        comp = 100 * 0.10 + (c - 100) * 0.08;
     }
     else{
        comp = 100 * 0.10 + 400 * 0.08 + (c - 500)* 0.06;
     }
     if( s <= 500){
        storage = s* 0.02;
     }
     else {
        storage = 500 * 0.02 + (s-500) * 0.015;
     }
     if ( d <= 200){
        transfer = 0;
     }
     else if(d <= 1000){
        transfer = (d - 200)*0.05;
     }
     else{
        transfer = 800*0.05 + (d-1000)*0.03;
     }
     double sum = comp + storage + transfer;
     if(l == 1){
        loyalty = sum;
     }
     else if(l == 2){
        loyalty = sum * (1-0.05);
     }
     else if(l == 3){
        loyalty = sum * (1-0.1);
     }
     double taxInc = loyalty + 15; 
     double total = taxInc * 1.08;
     System.out.printf("%.2f%n", total);
}    
}
