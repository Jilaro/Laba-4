package laba4;
import java.util.Random;

public class Exersice6 {

	public static void main(String[] args) {
        int rows = 4;   
        int cols = 6;   

        if (rows < 2 || cols < 2) {
            System.out.println("Массив должен иметь не менее 2 строк и 2 столбцов.");
            return;
        }

        Random rnd = new Random();
        int[][] a = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = rnd.nextInt(100);
            }
        }

        System.out.println("Исходный массив (" + rows + "x" + cols + "):");
        printMatrix(a);

        int removeRow = rnd.nextInt(rows);
        int removeCol = rnd.nextInt(cols);
        System.out.println("Будет удалена строка с индексом " + removeRow +
                           " и столбец с индексом " + removeCol + ".");

        int[][] b = new int[rows - 1][cols - 1];

        int bi = 0; 
        for (int i = 0; i < rows; i++) {
            if (i == removeRow) continue; 
            int bj = 0; 
            for (int j = 0; j < cols; j++) {
                if (j == removeCol) continue; 
                b[bi][bj] = a[i][j];
                bj++;
            }
            bi++;
        }

        System.out.println("Результирующий массив (" + (rows - 1) + "x" + (cols - 1) + "):");
        printMatrix(b);
    }

    private static void printMatrix(int[][] m) {
        for (int[] row : m) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }
}
