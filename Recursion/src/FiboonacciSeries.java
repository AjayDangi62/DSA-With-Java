public class FiboonacciSeries {
    public static int fibonacci(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        int fibn =fibonacci(n-1)+fibonacci(n-2);
        return fibn;
    }
    public static void main(String[] args) {
        System.out.println(fibonacci(7));

    }
}
