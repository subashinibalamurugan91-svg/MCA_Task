package arrayIID;

public class Program8 {
    public static void main(String[] args) {
        int[][] matrix = {{5, 6, 7}, {8, 9, 10}};
        int rows = 2, cols = 3;

        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
