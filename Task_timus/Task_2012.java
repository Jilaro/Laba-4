package Task_timus;
import java.util.Scanner;

public class Task_2012 {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numberoftask = in.nextInt();
		
		int difference = 12 - numberoftask;
		
		int time = difference * 45;
		
		if(time <= 240) {
			System.out.print("YES");
		}else {
			System.out.print("NO");
		}
		
		in.close();
	}

}
