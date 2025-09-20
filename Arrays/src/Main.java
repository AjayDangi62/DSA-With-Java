// Calculate the sum of all the elements in given array.
class Arrays {
    void SumOfArray() {
        int arr[] = {1, 5, 9, 8};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];

        }
        System.out.println(sum);


    }
}

public class Main {
    public static void main(String[] args) {

        Arrays obj = new Arrays();
        obj.SumOfArray();
    }
}