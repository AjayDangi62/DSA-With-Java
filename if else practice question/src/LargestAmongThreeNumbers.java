//Find the largest among three numbers.
import java.util.Scanner;
public class LargestAmongThreeNumbers {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter 1st number :");
        int num1 = sc.nextInt();
        System.out.print("Enter 2nd number :");
        int num2 = sc.nextInt();
        System.out.print("Enter 3rd number :");
        int num3 = sc.nextInt();
//        if(num1>num2&&num1>num3)
//            System.out.println(num1 +" is greater then  "+num3 +"and"+ num2);
//
//        if(num2>num1&&num2>num3)
//            System.out.println(num2 +" is greater then  "+num1 +"and"+ num3);
//
//        if(num3>num1&&num3>num2)
//            System.out.println(num3 +" is greater then "+num1 +"and"+ num2);


        int largest =( num1>=num2 &&num1>=num3) ? num1 :
                     ( num2>=num1 &&num2>=num3) ? num2 :num3;
        System.out.println(largest +" is largest among  "+ num1+", "+num2+" and "+num3);
    }
}
