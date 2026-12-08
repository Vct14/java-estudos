package beecrowd.execicio1037;
import java.util.Scanner;


public class Intervalo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		
		double X;
		
		X = sc.nextDouble();
		
		if (X >= 0 && X <= 25 ) {
			System.out.println("Intervalo [0,25]");
		}
		else if (X > 25 &&  X <= 50) {
			System.out.println("Intervalo (25,50]");
		}
		else if (X >= 75 && X <= 100) {
			System.out.println("Intervalo (75,100]");
		}
		else {
			System.out.println("Fora de intervalo");
		}

	}

}
