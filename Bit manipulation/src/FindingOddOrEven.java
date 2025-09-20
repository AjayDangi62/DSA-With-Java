public class FindingOddOrEven {
    public static void oddOEven(int n){
        int bitMask =1;
        if((n & bitMask)==0){
            System.out.println("Even number");
        }else{
            System.out.println("Odd Number");
        }
    }
    public static void main(String[] args) {
    oddOEven(2);;
    oddOEven(11);
    oddOEven(34);
    }
}

