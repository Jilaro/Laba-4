package laba4;

public class Exersice4 {

	public static void main(String[] args) {
        int n = 10;
        char[][] a = new char[n][n];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) a[i][j] = ' ';
        }

        for (int i = 0; i < n; i++) {
            a[i][0] = '*';      
            a[i][i] = '*';      
            a[n - 1][i] = '*';  
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) System.out.print(a[i][j]);
            System.out.println();
        }
    }
}