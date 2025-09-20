import java.util.ArrayList;
public class ClassRoom {
    public static void main(String[] args) {
        ArrayList<Integer>list =new ArrayList<>();
        ArrayList<Boolean>list2=new ArrayList<>();
        ArrayList<String>list3 =new ArrayList<>();
        // Operations on ArrayList
        //1. Add Element
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
  //      list.add(1,9);
        System.out.println(list.size());
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
        System.out.println();


        System.out.println(list);

        //2. Get Element
        int element = list.get(3);
        System.out.println(element);   // Both the ways are Correct
        System.out.println(list.get(2));

        //3. Remove Element
        list.remove(3);
        System.out.println(list);

        //4. Set Element At Index

        list.set(2,10);
        System.out.println(list);

        //5. Contains Element

        System.out.println(list.contains(1));
        System.out.println(list.contains(11));
    }
}
