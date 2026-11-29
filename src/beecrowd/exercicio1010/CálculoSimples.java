package beecrowd.exercicio1010;
import java.util.Scanner;

public class CálculoSimples {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		sc.useDelimiter("\\s+");
		
		int P1, QP1, P2, QP2;
		double VP1, VP2, Total;
		
		P1 = sc.nextInt();
		QP1 = sc.nextInt();
		VP1 = sc.nextDouble();
		
		P2 = sc.nextInt();
		QP2 = sc.nextInt();
		VP2 = sc.nextDouble();
		
		Total = (double) (VP1 * QP1) + (VP2 * QP2);
		
		System.out.printf("VALOR A PAGAR: R$ %.2f%n", Total);
		
		
		sc.close();
	}

}
