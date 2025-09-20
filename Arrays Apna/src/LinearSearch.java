public class LinearSearch {
    public static void main(String[] args) {
        int numbers[] ={2,4,5,6,8,10,12,14,16};
        int key=110;
        boolean found=false;
        for(int i=0;i<=numbers.length-1;i++){
            if(numbers[i]==key){
                System.out.println(i);
                 found=true;
                break;
            }
            }
    if(!found){
        System.out.println("Key not found");
    }
        }
    }

