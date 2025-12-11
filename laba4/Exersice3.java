package laba4;

public class Exersice3 {

	public static void main(String[] args) {
        int width = 23;   // число столбцов
        int height = 11;  // число строк

        int[][] rect = new int[height][width];

        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                rect[i][j] = 2;
            }
        }

        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(rect[i][j]); 
            }
            System.out.println();
        }
    }
}
