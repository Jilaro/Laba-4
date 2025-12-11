package laba4;
import java.util.Random;

public class Exersice5 {

	public static void main(String[] args) {
        int rows = 3; 
        int cols = 5;   

        int[][] a = new int[rows][cols];
        Random rnd = new Random();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = rnd.nextInt(100);
            }
        }

        System.out.println("Исходный массив (" + rows + "x" + cols + "):");
        printMatrix(a);

        int[][] t = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                t[j][i] = a[i][j];
            }
        }

        System.out.println("Транспонированный массив (" + cols + "x" + rows + "):");
        printMatrix(t);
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