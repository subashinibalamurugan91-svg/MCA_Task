package array;

public class EvenOddSeparate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};

        System.out.print("Even: ");
        for (int x : arr)
            if (x % 2 == 0)
                System.out.print(x + " ");

        System.out.print("\nOdd: ");
        for (int x : arr)
            if (x % 2 != 0)
                System.out.print(x + " ");
    }
}