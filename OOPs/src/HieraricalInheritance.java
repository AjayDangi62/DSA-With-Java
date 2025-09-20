public class HieraricalInheritance {
    public static void main(String[] args) {
     Mammals human =new Mammals();
     human.eat();
     Birds eagle = new Birds();
     eagle.breathe();
     eagle.fly();
    }
}
class Animals{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("Breates");
    }

}
class Mammals extends Animals{
    void walk(){
        System.out.println("Walkks");
    }
}
class Fish extends Animals{
    void swim(){
        System.out.println("Swims");
    }
}
class Birds extends Animals{
    void fly(){
        System.out.println("Flys");
    }
}