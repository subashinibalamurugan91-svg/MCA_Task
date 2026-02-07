package array;

import java.util.Arrays;

public class KLargest {
    public static void main(String[] args) {
        int[] arr = {3, 8, 6, 5};
        int k = 2;

        Arrays.sort(arr);

        for (int i = arr.length - 1; i >= arr.length - k; i--)
            System.out.print(arr[i] + " ");
    }
}
