public class GettersAndSetters {
    public static void main(String[] args) {
        Pens p1 =new Pens();
        p1.setcolor("Blue");
        System.out.println(p1.getcolor());
        p1.settip(5);
        System.out.println(p1.getTip());
        p1.setcolor("YELLOW");
        System.out.println(p1.getcolor());
    }
}
class Pens{
    private String color;
    private int tip;

    //getters for color

    String getcolor(){
        return this.color;
    }
    //getters for tip
    int getTip(){
        return this.tip;
    }

    //setters for color
    void setcolor(String newcolor){
        this.color =newcolor;
    }

    //setters for tip
    void settip(int newtip){
        this.tip=newtip;
    }
}
