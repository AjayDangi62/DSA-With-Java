public class MaxSumArrayUsingPefixArray {
    public static void UsingPefixArray(int numbers[]){
        int maxSum =Integer.MIN_VALUE;
        int prefix[]=new int[numbers.length];
        prefix[0]=numbers[0];
        for(int i=1
            ;i< numbers.length;i++){
           prefix[i]= prefix[i-1]+numbers[i];
        }
        for(int i=0;i<numbers.length;i++){
            int start =i;
            for(int j=i;j< numbers.length;j++){
                int end =j;
                int sum =0;
                sum =start==0?prefix[end]:prefix[end]-prefix[start-1];
                if(sum>maxSum) maxSum=sum;
            }


        }
        System.out.println("maxsum is "+maxSum);

    }
    public static void main(String[] args) {
        int numbers[] ={1,-2,6,-1,3};
        UsingPefixArray(numbers);
    }
}
