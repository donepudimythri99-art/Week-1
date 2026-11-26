import java.util.Scanner;
public class MaximumSubarray53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int a[] = new int[size];

        // Read array elements
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        int maxSum = Integer.MIN_VALUE;

        // Find maximum subarray sum
        for (int i = 0; i < size; i++) {
            int sum = 0;

            for (int j = i; j < size; j++) {
                sum = sum + a[j];

                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        System.out.println(maxSum);

        sc.close();
    }
}


