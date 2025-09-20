import java.util.*;
public class Strings {
    public static void printLetters(String str){
        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }
        System.out.println();
    }
  public static void main(String[] args) {
//        char arr[] = {'a', 'b', 'c', 'd'};
   //    String str = "abcd";
//        String str2 = new String("xyz");
//
//        //input
//        Scanner sc = new Scanner(System.in);
////        String name = sc.next();
//        String fullName = sc.nextLine();
//
//        //output
//
//        System.out.println(fullName.length());

        //concatenation
        String firstNAme ="Ajay";
        String LastName ="Dangi";
        String fullName =firstNAme+" "+LastName;
    //  System.out.println(fullName.charAt(3));
      printLetters(fullName);

    }
}
