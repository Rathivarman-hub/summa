package strings;

import java.util.Scanner;

public class Duplicate {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String str = sc.nextLine();
            int freq[] = new int[256];
            for (int i = 0; i < str.length(); i++) {
                freq[str.charAt(i)]++;
            }
            for (int i = 0; i < str.length(); i++) {
                if (freq[str.charAt(i)] != 0) {
                    System.out.print(str.charAt(i));
                    freq[str.charAt(i)] = 0;
                }
            }
        }
    }
}
