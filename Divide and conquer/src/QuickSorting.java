import java.util.Arrays;

public class QuickSorting {
    public static void printArr(int arr[]){
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void quickSort(int arr[],int si,int ei){
        //base case
        if(si>=ei){
            return;
        }
        //kaam
        //last element
        int pIdx =partition(arr,si,ei);
        quickSort(arr,si,pIdx-1); //left
        quickSort(arr,pIdx+1,ei);
    }
    public static int partition(int arr[],int si,int ei){
        int pivot =arr[ei];
        int i=si-1;// To make place for all elements smaller than pivot

        for(int j=si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j] =arr[i];
                arr[i] =temp;
            }
        }
        i++;
        int temp =pivot;
        arr[ei] =arr[i];
        arr[i] =temp;
        return i;
    }
    public static void main(String[] args) {
        int arr[] ={6,7,3,9,8,2,5};
        quickSort(arr,0, arr.length-1);
        printArr(arr);
    }
}
