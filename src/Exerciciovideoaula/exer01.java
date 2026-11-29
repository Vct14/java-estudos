package Exerciciovideoaula;
import java.util.Scanner;

public class exer01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double N1, N2, Total;
		
		N1 = sc.nextDouble();
		N2 = sc.nextDouble();
		sc.close();
		
		Total = N2 + N1;
		
		System.out.printf("NOTA FINAL = %.1f%n", Total);
		if (Total < 60) {
			System.out.println("REPROVADO");
		}
		else {
			System.out.println("APROVADO");
		}
		
		
	}

}
