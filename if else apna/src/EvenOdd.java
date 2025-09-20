
import java.util.*;
public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  number : ");
        int number = sc.nextInt();
//        if(number %2==0)
//            System.out.println("even");
//        else
//            System.out.println("odd");
        String type = (number%2==0)?"even":"odd";
        System.out.println(type);
    }
}
