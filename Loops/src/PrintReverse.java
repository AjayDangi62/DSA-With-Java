//Print the sum of n natural number where n is the input
import java.util.Scanner;
public class PrintReverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n=sc.nextInt();
        int sum =0;
        for(int num =n;num>=1;num--){
            System.out.println(num);
            sum =sum+num;
        }
        System.out.println(sum);
    }

}
