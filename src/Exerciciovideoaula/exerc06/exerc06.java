package Exerciciovideoaula.exerc06;
import java.util.Scanner;

public class exerc06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		

		int Idade = sc.nextInt();
		int Soma = 0;
		int Cont = 0;
		
		while (Idade >= 0) {
			Soma += Idade;
			Cont += 1;
			
			
			Idade = sc.nextInt();
		}
		
		if (Cont > 0 ) {
		double Media = (double) Cont / Soma;
		System.out.printf("%.2f%n", Media);
		}
		else {
			System.out.println("impossivel calcular");
		}
		sc.close();
	}

}
