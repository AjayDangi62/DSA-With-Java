//Find whether a number is prime or not using conditional logic.
import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number :");
        int n =sc.nextInt();
         if(n<=1){
             System.out.println(n+" is not a prime number ");

         }
         else {
             int i=2;
             while(i<=n/2){
                 if(n%i==0){
                     System.out.println(n+" is not a prime number ");
                     break;
                 }
                 i++;
             }
             if(i>n/2)
             {
                 System.out.println(n+" is a prime number");
             }
         }

    }
}
