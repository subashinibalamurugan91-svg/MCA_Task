package arrayIID;

public class Program5 {
    public static void main(String[] args) {
        double[][] matrix = {{1, 2}, {3, 4}};

        double det = matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];

        if (det == 0) {
            System.out.println("Inverse not possible");
            return;
        }

        double[][] inverse = new double[2][2];

        inverse[0][0] = matrix[1][1] / det;
        inverse[0][1] = -matrix[0][1] / det;
        inverse[1][0] = -matrix[1][0] / det;
        inverse[1][1] = matrix[0][0] / det;

        System.out.println("Inverse Matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(inverse[i][j] + " ");
            }
            System.out.println();
        }
    }
}
