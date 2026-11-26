 import java.util.Scanner;
public class MissingNumber268 {
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int a[] = new int[size];

        
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        
        for (int i = 0; i <= size; i++) {
            int count = 0;

            for (int j = 0; j < size; j++) {
                if (a[j] == i) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                System.out.println(i);
                break;
            }
        }

        sc.close();
    }
}

