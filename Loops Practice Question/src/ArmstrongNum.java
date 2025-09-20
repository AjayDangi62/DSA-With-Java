public class ArmstrongNum {
    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 to 1000:");

        for (int num = 1; num <= 1000; num++) {
            int original_num = num;
            int sum = 0;
            int temp = num;

            while (temp > 0) {
                int digit = temp % 10;
                sum += digit * digit * digit;
                temp = temp / 10;
            }

            if (sum == original_num) {
                System.out.print(original_num + " ");
            }
        }
    }
}
