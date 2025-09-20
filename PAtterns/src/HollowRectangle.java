import org.w3c.dom.ls.LSOutput;

public class HollowRectangle {
    public static void hollow_rect(int rows,int cols){
        for(int i =1;i<=rows;i++){
            // outer loops
            for(int j=1;j<=cols;j++){
                //inner coloumns
                if(i==1||i==rows||j==1||j==cols){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");

                }
            }
            System.out.println();

        }
    }

    public static void main(String[] args) {
        hollow_rect(4,5);
    }
}
