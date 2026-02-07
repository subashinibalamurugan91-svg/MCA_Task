package array;

import java.util.Arrays;

public class ArrayRotation {

    static int[] leftRotate(int[] arr, int n) {
        int len = arr.length;
        int[] res = new int[len];

        for (int i = 0; i < len; i++)
            res[i] = arr[(i + n) % len];

        return res;
    }

    static int[] rightRotate(int[] arr, int n) {
        int len = arr.length;
        return leftRotate(arr, len - n);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println(Arrays.toString(leftRotate(arr, 2)));
        System.out.println(Arrays.toString(rightRotate(arr, 1)));
    }
}
