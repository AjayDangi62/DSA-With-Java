public class Overrideings {
    public static void main(String[] args) {
        Deer d =new Deer();
        d.eat();
    }
}
class Anima{
    void eat(){
        System.out.println("Eats");
    }
}
class Deer extends Anima{
    void eat(){
        System.out.println("Eats Grass");
    }
}