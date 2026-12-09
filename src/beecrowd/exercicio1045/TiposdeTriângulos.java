package beecrowd.exercicio1045;
import java.util.Scanner;

public class TiposdeTriângulos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double A, B, C, aux;
		
		A = sc.nextDouble();
		B = sc.nextDouble();
		C = sc.nextDouble();
		sc.close();
		
		if (A < C) {
			aux = A;
			A = C;
			C = aux;
		} if (A < B) {
			aux = A;
			A = B;
			B = aux;
		} if (B < C) {
			aux = B;
			B = C;
			C = aux;
		}
		
		
		if (A >= B + C) {
			System.out.println("NAO FORMA TRIANGULO");
		}
		else {
			
			if (Math.pow(A, 2) == Math.pow(B, 2) +  Math.pow(C, 2)) {
					System.out.println("TRIANGULO RETANGULO");
		}
			else if (Math.pow(A, 2) > Math.pow(B, 2) + Math.pow(C, 2)) {
				System.out.println("TRIANGULO OBTUSANGULO");
		}
			else if (Math.pow(A, 2) < Math.pow(B, 2) + Math.pow(C, 2)) {
				System.out.println("TRIANGULO ACUTANGULO") ;
		}
			if (A == B && A == C && B == C) {
			System.out.println("TRIANGULO EQUILATERO");
		}   else if (A == B || B == C || A == C) {
			System.out.println("TRIANGULO ISOSCELES");
		}
		
		}
	}

}
