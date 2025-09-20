//Check if a triangle is valid or not based on angles or sides.
import java.util.Scanner;
public class TriangleChecker {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("side 1 :");
        int side1= sc.nextInt();
        System.out.print("side 2 :");
        int side2= sc.nextInt();
        System.out.print("side 3 :");
        int side3= sc.nextInt();
        System.out.print("angle 1 :");
        int angle1= sc.nextInt();
        System.out.print("angle 2:");
        int angle2= sc.nextInt();
        System.out.print("angle 3 :");
        int angle3= sc.nextInt();

        boolean Validsides =side1 + side2 > side3 &&
                            side2 + side3 > side1 &&
                            side3 + side1 > side2 ;
        boolean ValidAngles =(angle1+angle2+angle3) ==180;
        if(ValidAngles && Validsides){
            System.out.println("The triangle is perfect");

        }
        else
            System.out.println("Imperfect triangle");
    }
}
