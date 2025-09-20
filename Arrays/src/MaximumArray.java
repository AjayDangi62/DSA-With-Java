// Calculate the maximum value out of all the elements in the array.
class Array{
    void MaxOfArray(){
        int arr[] ={4,5,7,9,2,5,10,15};
        int ans =0;
        for(int i =0;i<arr.length;i++){
            if(arr[i]>ans){
                ans =arr[i];

            }
        }
        System.out.println(ans);

    }
}
public class MaximumArray {
    public static void main(String[] args) {
        Array obj = new Array();
        obj.MaxOfArray();
    }
}

