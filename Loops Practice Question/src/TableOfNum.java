//Table of a number (e.g., 2 × 1 = 2, ..., 2 × 10 = 20).
import java.util.Scanner;
public class TableOfNum {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        for(int i =1;i<=10;i++){
            int ans=n*i;
            System.out.println(n +" * " +i+ " = "+ ans);

        }


    }
}
