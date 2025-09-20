import java.util.*;
public class LargestOfTwoNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int first = sc.nextInt();

        System.out.print("Enter Second number : ");
        int Second = sc.nextInt();

        if(first>=Second) {
            System.out.println("first : " + first);

        }
         else{
            System.out.println("Second : " + Second );
        }
    }
}
