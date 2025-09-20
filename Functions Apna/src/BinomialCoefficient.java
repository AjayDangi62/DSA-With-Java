public class BinomialCoefficient {
    public static int fact(int n){

        int product = 1;
        for(int i =1;i<=n;i++) {
            product = product * i;

        }
        return product;
    }
    public static int binCoeff(int n , int r){
        int fact_n =fact(n);
        int fact_r = fact(r);
        int factNmR =fact(n-r);
        int binCoeff = ((fact_n)/(fact_r*factNmR));
        return binCoeff;
    }
    public static void main(String[] args) {


        System.out.println(binCoeff(10,5));
    }
}

