package arrays;

import java.util.Scanner;

public class SecondLargest {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int size = sc.nextInt();
            int arr[] = new int[size];
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
            }
            int firstLargest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;
            for (int i = 0; i < size; i++) {
                if (arr[i] > firstLargest) {
                    secondLargest = firstLargest;
                    firstLargest = arr[i];
                } else if (arr[i] > secondLargest && arr[i] != firstLargest) {
                    secondLargest = arr[i];
                }
            }
            System.out.println("Second Largest : " + secondLargest);

        }
    }
}
