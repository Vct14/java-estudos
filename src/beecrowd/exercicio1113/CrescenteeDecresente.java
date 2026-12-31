package beecrowd.exercicio1113;
import java.util.Scanner;

public class CrescenteeDecresente {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner (System.in);
		
		int X = sc.nextInt();
		int Y = sc.nextInt();
		
		while (X != Y) {
			if (X < Y) {
				System.out.println("Crescente");
			}
			else {
				System.out.println("Decrescente");
			}
			X = sc.nextInt();
			Y = sc.nextInt();
		}
		sc.close();
	}

}
