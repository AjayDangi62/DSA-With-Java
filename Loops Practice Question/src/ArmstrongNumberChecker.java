//Check if a number is Armstrong (e.g., 153 = 1³+5³+3³).
import java.util.Scanner;
public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();
        int original_num =num;
        int sol =0;
        while(num>0){
            int digit = num%10;
            sol =  sol +(digit *digit*digit);
             num =num/10;

        }
        System.out.println(sol);
        if(original_num==sol){
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not an Armstrong Number");
        }
    }
}
