import java.util.*;
public class InbuiltSorting {
    public static void printArr(Integer arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Integer arr[]={5,4,1,3,2};

        printArr(arr);

        Arrays.sort(arr,2,4,Collections.reverseOrder());
        printArr(arr);


    }
}
