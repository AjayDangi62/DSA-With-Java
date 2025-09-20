public class AbstractClass {
    public static void main(String[] args) {
      Horse h =new Horse();
      h.eat();
      h.walk();
        System.out.println(h.color);
      h.Changecolour();
        System.out.println(h.color);
      Chicken chick =new Chicken();
      chick.eat();
      chick.walk();
    }
}
abstract class Animaal{
    String color;
    Animaal(){
        color ="Brown";
    }
    void eat() {
        System.out.println("Animals Eats");
    }
        abstract void walk();
}
 class Horse extends Animaal{
    void Changecolour(){
        color ="Dark Brown";
    }
    void walk(){
        System.out.println("walks on 4 leg");
    }
 }
 class Chicken extends Animaal{
     void Changecolour(){
         color ="Yellow";
     }
    void walk(){
        System.out.println("walks on 2 leg");
    }
 }
