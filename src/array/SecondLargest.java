package array;

import java.util.Arrays;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {7, 10, 5, 6};

        Arrays.sort(arr);
        System.out.println(arr[arr.length - 2]);
    }
}
