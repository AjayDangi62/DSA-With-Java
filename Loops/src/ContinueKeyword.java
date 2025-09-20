//WAP to print 1 to 50 numbers except the multiple of 3
public class ContinueKeyword {
    public static void main(String[] args) {
        for(int num=1;num<=50;num++){
            if(num%3==0){
                continue;
            }
            else{
                System.out.println(num);
            }
        }
    }
}
