public class MatrixMultiplication {
    public static void main(String[] args) {
        // 定義矩陣 A (2x3)
        double[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };

        // 定義矩陣 B (3x2)
        double[][] B = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        // 呼叫矩陣乘法方法
        double[][] C = multiply(A, B);

        // 印出結果
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[0].length; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static double[][] multiply(double[][] A, double[][] B) {
        int rowsA = A.length;
        int colsA = A[0].length;
        int colsB = B[0].length;
        double[][] C = new double[rowsA][colsB];

        // --- 這裡就是你要寫作業的地方 (三層迴圈) ---
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    // 根據投影片公式：C[i][j] = sum(A[i][k] * B[k][j])
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }
}