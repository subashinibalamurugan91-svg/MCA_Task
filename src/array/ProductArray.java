package array;

public class ProductArray {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4};
        int product = 1;

        for (int x : arr)
            product *= x;

        System.out.println(product);
    }
}
