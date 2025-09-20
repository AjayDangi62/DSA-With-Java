import java.util.Scanner;
public class PrintNo1ToN {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        int i =1;
        int sum =0;
        while (i <=n) {
            System.out.print(i + (" "));
            i++;
            sum =sum+i;
        }
        System.out.println();
        System.out.println(sum);
    }
}
