package array;

import java.util.HashSet;

public class Duplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 4};
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> dup = new HashSet<>();

        for (int x : arr) {
            if (!seen.add(x))
                dup.add(x);
        }

        for (int x : dup)
            System.out.print(x + " ");
    }
}
