public class AccessModifiers {
    public static void main(String[] args) {
        BAnkAccount myACC = new BAnkAccount();
        myACC.username ="Ajay";
        System.out.println(myACC.username);
        myACC.setPassword("12345");
        //System.out.println(myACC.setPassword());//I cannot access it diectly because
               // it is defined in private so for access it i need getter and setter function

    }

}
class BAnkAccount{
    public String username ;
     private String Password;

     public void setPassword(String pwd){
         Password =pwd;
     }
}
