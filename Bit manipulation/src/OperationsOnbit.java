public class OperationsOnbit {
    public static int clearIthBit(int n,int i){
        int bitMAsk =~(1<<i);
        return n&bitMAsk;
    }
    public static int setIthBitMask(int n,int i){
        int bitMask = 1<<i;
        return n|bitMask;
    }
    public static int getIthBit(int n,int i){
        int bitMask =1<<i;
        if((n & bitMask)==0)
            return 0;
        else
            return 1;

    }
    public static int updateIthBit(int n,int i,int newBit){
        if(newBit ==0){
            return clearIthBit(n,i);
        }else{
            return setIthBitMask(n,i);
        }
    }
    public static int clearLastIbit(int n,int i){
        int BitMask =~(0)<<i;
        return n&BitMask;
    }
    public static int ClearRangeOfBits(int n,int i,int j){
        int a =((~0)<<j+1);
        int b=(1<<i)-1;
        int BitMAsk = a|b;
        return n&BitMAsk;
    }
    public static void main(String[] args) {
        System.out.println(clearIthBit(10,1));
       // System.out.println(getIthBit(10,3));;
        System.out.println(updateIthBit(10,2,1));
        System.out.println(clearLastIbit(15,2));
        System.out.println(ClearRangeOfBits(10,2,4));
    }
}
