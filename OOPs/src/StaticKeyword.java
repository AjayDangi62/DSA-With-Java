public class StaticKeyword {
    public static void main(String[] args) {
        Studentss s1 =new Studentss();
        s1.schoolName ="RCHSS";
        Studentss s2 =new Studentss();
        System.out.println(s2.schoolName);


    }
}
class Studentss{
    String name;
    int roll;

    static String schoolName;

    void setname(String name){
        this.name=name;

    }
    String getname(){
        return this.name;
    }


}