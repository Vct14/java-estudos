package beecrowd.exercicio1046;
import java.util.Scanner;

public class TempodeJogo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int Total;
		int inicio = sc.nextInt();
		int fim =  sc.nextInt();
		sc.close();
		
		if (inicio > fim) {
			Total = (24 - inicio) + fim;
		}
		else if (inicio == fim){
			Total = 24;
		}
		else {
			Total = fim - inicio;
		}
		System.out.println("O JOGO DUROU " + Total + " HORA(S)");
	}

}
