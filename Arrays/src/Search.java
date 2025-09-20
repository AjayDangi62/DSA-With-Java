//Search the given element x in the array IF present then return the index else return -1.
class Arr{
    void SearchOfArray(){

        int arr[] ={2,4,5,3,6,8,9,5,78,15,45};
        int x =5;
        int ans =-1;

        for(int i=0;i< arr.length;i++){
            if(arr[i]==x) {
                ans = i;
                break;
            }
        }
            System.out.println("Found "+ x + " at index "+ ans);

    }
}
public class Search{
    public static void main(String[] args) {

        Arr obj =new Arr();
        obj.SearchOfArray();
    }
}
