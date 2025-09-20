//Find the sum of digits in given no n
import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int original_num =n;
        int count =0;
        while(n>0){
            sum +=n%10;
            n=n/10;
            count++;

        }
        System.out.println("Sum of digits "+original_num+" = "+sum+" Count = "+count);
    }
}
