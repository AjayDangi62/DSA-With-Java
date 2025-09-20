public class MaxsumArray {
    public static void maxminSubarray(int numbers[]){
        int maxsum =Integer.MIN_VALUE;
        for(int i =0;i< numbers.length;i++){
            int start =i;
            for(int j=i;j<numbers.length;j++){
                int end =j;
                int sum =0;

                for(int k=start;k<=end;k++){
                    System.out.print(numbers[k]+" ");
                    sum=sum+numbers[k];

                }
                if(sum>maxsum) maxsum=sum;
                System.out.println("sum -->"+ sum);

                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Maximum sum of subarray is "+maxsum);
    }

    public static void main(String[] args) {
        int numbers[]={1,-2,6,-1,3};
        maxminSubarray(numbers);
    }
}
