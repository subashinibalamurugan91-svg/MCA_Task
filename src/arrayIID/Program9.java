package arrayIID;

public class Program9 {
    public static void main(String[] args) {
        int[][] matrix = {
            {2, 0, 1},
            {0, 3, 0},
            {1, 0, 4}
        };

        int sum = 0;

        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
        }

        System.out.println("Sum of Diagonal Elements: " + sum);
    }
}
