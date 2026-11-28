package arrays;

import java.util.Scanner;

public class EvenAndOdd {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int size = sc.nextInt();
            int arr[] = new int[size];
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
            }
            int oddCount = 0, evenCount = 0;
            for (int i = 0; i < size; i++) {
                if (arr[i] % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
            }
            System.out.println("Even : " + evenCount);
            System.out.println("Odd : " + oddCount);
        }
    }
}
