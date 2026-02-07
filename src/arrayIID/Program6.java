package arrayIID;

public class Program6 {
    public static void main(String[] args) {
        int[][] matrix = {
            {0, 0, 3},
            {0, 0, 0},
            {1, 0, 0}
        };

        int zeroCount = 0;
        int total = 3 * 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matrix[i][j] == 0)
                    zeroCount++;
            }
        }

        if (zeroCount > total / 2)
            System.out.println("Sparse Matrix");
        else
            System.out.println("Not a Sparse Matrix");
    }
}
