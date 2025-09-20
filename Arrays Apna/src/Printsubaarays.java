public class Printsubaarays {
    public static void subArrays(int numbers[]){
        int ts=0;
        int minsum=Integer.MAX_VALUE;
        int maxsum=Integer.MIN_VALUE;
        for(int i =0;i< numbers.length;i++){
            int start= i;
            for(int j=i;j< numbers.length;j++){
                int end = j;
                int sum =0;
                for(int k=start;k<=end;k++){
                    System.out.print(numbers[k]+" ");
                      sum=sum+numbers[k];

                }
                if(sum>maxsum) maxsum=sum;
                if(sum<minsum) minsum=sum;
                ts++;
                System.out.println("sum is ->"+sum);
                System.out.println();
            }

            System.out.println();

        }
        System.out.println(("total subarrays is "+ts));
        System.out.println("Maximum value of subarrays is "+maxsum);
        System.out.println("Minimum value of subarrays is "+minsum);
    }
    public static void main(String[] args) {
        int numbers[]={1,-2,6,-1,3};
     subArrays(numbers);
    }
}
