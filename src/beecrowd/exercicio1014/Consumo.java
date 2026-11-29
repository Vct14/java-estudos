package beecrowd.exercicio1014;
import java.util.Scanner;

public class Consumo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int X;
		double Y, Kml;
		
		X = sc.nextInt();
		Y = sc.nextDouble();
		
		Kml = X / Y;
		
		System.out.printf("%.3f km/l%n", Kml);
		
		sc.close();
	}

}
