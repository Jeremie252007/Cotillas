import java.util.*;
public class Code1
{
    public static void main (String[]args){
       Scanner sc = new Scanner(System.in);
       int num;
       do{
           System.out.print("Enter number (1-100): ");
           num = sc.nextInt();
       }while(num < 1 || num > 100);   
    }
}