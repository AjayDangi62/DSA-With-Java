public class SumofNaturalNum {
    public static int sumofNnatural(int n){
        if(n==1){
            return 1;
        }
        n=n+sumofNnatural(n-1);
        return n;
    }
    public static void main(String[] args) {
        System.out.println(sumofNnatural(10));
    }
}
