package Exerciciovideoaula;
import java.util.Scanner;

public class exer03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		
		int minutos = sc.nextInt();
		sc.close();
		
		double conta = 50.0;
		if (minutos > 100) {
			conta += (minutos - 100) * 2.0;
			/* O operador "+=", pode ser um jeito de abreviar a Adição. Mas, funciona com outros operadores como: Subtração(-=),Multiplicacao(*=),etc. */
			
		}
		
		System.out.printf("Valor da conta = R$ %.2f%n", conta);
		
	}

}
