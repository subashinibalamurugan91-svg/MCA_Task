package array;

public class SumArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int sum = 0;

        for (int x : arr)
            sum += x;

        System.out.println(sum);
    }
}
