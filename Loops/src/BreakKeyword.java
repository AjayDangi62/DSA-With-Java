//Print the first multiple of 5 which is also a multiple of 7
public class BreakKeyword {
    public static void main(String[] args) {
        int num=1;
        while(true){
            if(num%5==0 && num%9==0){
                System.out.println("Ans found "+num);
            break;

            }num++;
        }
    }
}
