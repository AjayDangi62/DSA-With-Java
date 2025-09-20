//Find whether a year is a century year and leap year both.
import java.util.Scanner;
public class YearIsLeapOrCentury {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the year :");

        int year =sc.nextInt();

        if(year%100==0)
        {
            if(year%400==0)
            {
                System.out.println(year+"is the leap year and century year");

            }
            else{
                System.out.println(year+"is not a leap year but a century year");

            }
        }
        else {
            System.out.println(year+" is not  a century year");
        }
    }
}
