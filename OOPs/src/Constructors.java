public class Constructors {
    public static void main(String[] args) {
      Student s1 =new Student(); //Default constructors
      Student s2 =new Student("Ajay"); //Parameterized connstructor
      Student s3 =new Student(123);
        System.out.println(s2.name);
        System.out.println(s3.roll);

    }
}
class Student{
    String name;
    int roll;

    //COnstructors
    Student() {
        System.out.println("Constructor is called........");
    }
        Student(String name) {
            this.name = name;

        }
    Student(int roll){
        this.roll =roll;

    }
}