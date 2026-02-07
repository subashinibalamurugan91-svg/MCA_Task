package array;

import java.util.Arrays;

public class CopyArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = Arrays.copyOf(arr1, arr1.length);

        System.out.println(Arrays.toString(arr2));
    }
}
