//Check if a number is palindrome (e.g., 121 is palindrome).
import java.util.Scanner;
public class PallindromeChecker {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int num = sc.nextInt();
        int original_num =num;
        int rev = 0;
        while(num>0){
            int digit = num%10;
            rev = rev*10+digit;
            num = num/10;
        }
        if(original_num==rev){
            System.out.println(original_num +" is a Palindrome Number");
        }
        else{
            System.out.println(original_num +" is not a Palindrome Number");
        }

    }
}
