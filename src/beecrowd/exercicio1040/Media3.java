package beecrowd.exercicio1040;
import java.util.Scanner;

public class Media3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double N1 = sc.nextDouble();
		double N2 = sc.nextDouble();
		double N3 = sc.nextDouble();
		double N4 = sc.nextDouble();
		
		float Media = (float) ((N1 * 2 ) + (N2 * 3) + (N3 * 4) + (N4 * 1)) / 10;
		
		System.out.printf("Media: %.1f%n", Media);
		if (Media >= 7) {
			System.out.println("Aluno aprovado.");
		}
		else if (Media < 5) {
			System.out.println("Aluno reprovado.");
		}
		else if (Media >=5 && Media <= 7) {
			float exame = sc.nextFloat();
			System.out.println("Aluno em exame.");
			float MediaF = (float) (Media + exame) / 2;
			System.out.printf("Nota do exame: %.1f%n", exame);
			if (MediaF < 5) {
				System.out.println("Aluno reprovado.");
				System.out.printf("Media final: %.1f%n", MediaF);
			}
			else {
				System.out.println("Aluno aprovado.");
				System.out.printf("Media final: %.1f%n", MediaF);
		}
				
			sc.close();
			
		}
	
	}

}
