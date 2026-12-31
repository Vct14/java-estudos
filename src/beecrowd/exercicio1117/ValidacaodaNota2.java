package beecrowd.exercicio1117;
import java.util.Scanner;

public class ValidacaodaNota2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		
		
		double nota1 = sc.nextDouble();
	
		while (nota1 < 0 || nota1 > 10 ) {
			System.out.println("nota invalida");
			nota1 = sc.nextDouble();
		}
		double nota2 = sc.nextDouble();
		while (nota2 < 0 || nota2 > 10 ) {
			System.out.println("nota invalida");
			nota2 = sc.nextDouble();
		}
		double media = (nota1 + nota2) / 2;
		System.out.printf("media = %.2f%n", media);	
	}
}
