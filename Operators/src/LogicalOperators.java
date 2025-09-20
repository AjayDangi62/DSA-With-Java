public class LogicalOperators {
    public static void main(String[] args) {
        int a = 10, b = 15, c = 5;
        //&& Operators
        System.out.println((a < b) && (b > c));
        System.out.println((a > b) && (b < c));

//        || Operators
        System.out.println((a > b) || (b < c));
        System.out.println((a < b) || (b < c));

//        ! Operators
        System.out.println(!(a==b));
        System.out.println(!(a<b));


    }
}
