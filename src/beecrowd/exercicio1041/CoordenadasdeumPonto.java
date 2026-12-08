package beecrowd.exercicio1041;
import java.util.Scanner;

public class CoordenadasdeumPonto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double X, Y;

		X = sc.nextDouble();
		Y = sc.nextDouble();
		sc.close();
		
		if (X == 0 && Y == 0 ) {
			System.out.println("Origem");
		}
		else if (X > 0 && Y > 0) {
			System.out.println("Q1");
		}
		else if (X < 0 && Y > 0) {
			System.out.println("Q2");
		}
		else if (X < 0 && Y < 0) {
			System.out.println("Q3");
		}
		else {
			System.out.println("Q4");
		}
	}

}
