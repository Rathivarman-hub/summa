package arrays;

import java.util.Scanner;

public class LargestAndSmallest {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int size = sc.nextInt();
            int arr[] = new int[size];
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
            }
            int largest = Integer.MIN_VALUE, smallest = Integer.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                if (arr[i] > largest) {

                    largest = arr[i];
                }
                if (arr[i] < smallest) {
                    smallest = arr[i];
                }
            }
            System.out.println("Largest : " + largest);
            System.out.println("Smallest : " + smallest);
        }
    }
}
