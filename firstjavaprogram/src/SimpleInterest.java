import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ythe value of Principal : ");
        float p= sc.nextFloat();
        System.out.print("Enter the value of rate :");
        float r =sc.nextFloat();
        System.out.print("Enter the value of time : ");
        float t = sc.nextFloat();
        float si =(p*r*t)/100;
        System.out.println("The simple interest is "+si);
    }
}
