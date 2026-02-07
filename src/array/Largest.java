package array;


public class Largest {
    public static void main(String[] args) {
        int[] arr = {7, 2, 10, 5};
        int max = arr[0];

        for (int x : arr)
            if (x > max)
                max = x;

        System.out.println(max);
    }
}
