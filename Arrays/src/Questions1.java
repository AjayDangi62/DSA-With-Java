// count the no of occurrence of a particular element x in array.
import java.util.Scanner;
public class Questions1 {

    static int CountOccurrence(int arr[],int x) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                count++;
            }
        }
        return count;

    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of array :");
        int n =sc.nextInt();
        int[] arr =new int[n];

        System.out.println("Enter "+ n + " Elements ");
        for(int i =0;i< arr.length;i++){
            arr[i] =sc.nextInt();
        }
        System.out.println("Enter the value of x ");
        int x = sc.nextInt();

        System.out.println("Count of x :"+ CountOccurrence(arr,x));
    }
}

