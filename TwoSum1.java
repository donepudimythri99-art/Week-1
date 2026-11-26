
  import java.util.Scanner;

class TwoSum1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int a[] = new int[size];

        // Read array elements
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        // Read target
        int target = sc.nextInt();

        // Find the two numbers
        for (int i = 0; i < size; i++) {
            for (int j =0; j < size; j++) {
                if (a[i] + a[j] == target) {
                    System.out.println("[" + i + ", " + j+ "]");
                    
                }
            }
        }

    }
}