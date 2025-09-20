//Check if a number is strong (145 = 1! + 4! + 5!)
import java.util.Scanner;
public class StrongNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original_num =n,sum = 0;
        while (n > 0) {
            int digit = n % 10;
            n = n/10;
            int fact =1;
            for(int i =1;i<=digit;i++){

                fact *= i;
            }
            sum+=fact;
        }
        if(sum==original_num){
            System.out.println(original_num +" is a Strong Number  ");

        }
        else{
            System.out.println(original_num+" is not a Strong Number");
        }
    }
}
