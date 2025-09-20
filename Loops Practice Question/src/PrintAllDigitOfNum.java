//Print all digits of a number (e.g., 123 → 1 2 3).
import java.util.Scanner;
public class PrintAllDigitOfNum {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        int rev=0;
        while(n>0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        while(rev>0){
            int ans =rev%10;
            System.out.print(ans+" ");
            rev/=10;
        }

    }
}
