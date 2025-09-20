//Count number of digits in a number.
import java.util.Scanner;
public class CountNumber {
    public static void main(String[] args) {
     Scanner sc =new Scanner(System.in);
     int n =sc.nextInt();
     int original_num= n;
     int count=0;
     while(n>0){
         n=n/10;
         count ++;
     }
        System.out.println(original_num +" has "+count +" number of digits ");
    }
}
