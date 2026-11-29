package beecrowd.exercicio1036;
import java.util.Scanner;

public class FórmuladeBhaskara {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double A, B, C;
		double Delta, R1, R2;
		
		A = sc.nextDouble();
		B = sc.nextDouble();
		C = sc.nextDouble();
		
		
		Delta = Math.pow(B, 2) - (4 * A * C);
		
		if (A == 0 || Delta < 0) { 
			System.out.println("Impossivel calcular");
		} else {
			R1 = (-B + Math.sqrt(Delta)) / (2 * A);
			R2 = (-B - Math.sqrt(Delta)) / (2 * A);
			
			System.out.printf("R1 = %.5f%n", R1);
			System.out.printf("R2 = %.5f%n", R2);
		}
	  
		sc.close();
		
		
	}	
		
		
	}
	

