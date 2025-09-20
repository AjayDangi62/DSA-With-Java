//Count the no.of digits for given  no. n
import java.util.Scanner;
public class CountNumber {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        int original_num=n;
        while(n>0){
            n=n/10;
            count++;
        }
        System.out.println(count);
    }
}
