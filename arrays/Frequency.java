package arrays;

import java.util.*;

public class Frequency {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int size = sc.nextInt();
            int arr[] = new int[size];
            boolean visited[] = new boolean[size];
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
            }
            for (int i = 0; i < size; i++) {
                if (visited[i]) {
                    continue;
                }
                int count = 0;
                for (int j = 0; j < size; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        visited[j] = true;
                    }
                }
                System.out.println(arr[i] + " -> " + count);
            }
        }
    }
}
