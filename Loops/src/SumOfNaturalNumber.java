//Print the sum of n natural number where n is the input
import java.util.Scanner;
        public class SumOfNaturalNumber {
            public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
                System.out.print("Enter the numbers : ");
                int n= sc.nextInt();
                int num =1;
                int sum=0;
                while(num<=n){
                    System.out.println(num);
                    sum =num+sum;
                    num++;

                }
                System.out.println(sum);

            }
        }



