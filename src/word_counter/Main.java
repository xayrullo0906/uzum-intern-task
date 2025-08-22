package word_counter;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter str: ");
        String str = sc.nextLine();

        System.out.print("enter n: ");
        int n = sc.nextInt();

        findWords(str, n);
    }

    public static void findWords(String str, int n) {
        String[] words = str.split("\\s+");
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        boolean found = false;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == n) {
                System.out.println(entry.getKey());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Hech qanday so‘z topilmadi!");
        }
    }
}


