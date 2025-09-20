public class Inheritance {
    public static void main(String[] args) {
      Dog tommy =new Dog();
      tommy.legs =4;
        System.out.println(tommy.legs);
        tommy.eat();
    }
}
//Parent or base class
class Animal{
    String color;

    void eat(){
        System.out.println("Eats");
    }
    void breathe(){
        System.out.println("Breate");
    }
}

class Mammal extends Animal{
    int legs;
}
class Dog extends Mammal{
    String breed;
}
//Derived class
//class Fish extends Animal{
//    int fins;
//
//    void swims(){
//        System.out.println("Swims in Water");
//    }
//}