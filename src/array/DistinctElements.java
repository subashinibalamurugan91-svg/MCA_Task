package array;

import java.util.HashMap;

public class DistinctElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3};
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : arr)
            map.put(x, map.getOrDefault(x, 0) + 1);

        for (int x : map.keySet()) {
            if (map.get(x) == 1)
                System.out.print(x + " ");
        }
    }
}
