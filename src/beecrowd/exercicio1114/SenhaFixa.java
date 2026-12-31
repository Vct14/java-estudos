package beecrowd.exercicio1114;
import java.util.Scanner;

public class SenhaFixa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		
		int input, Rcorreta = 2002;
		input = sc.nextInt();
		
		while (input != Rcorreta) {
			System.out.println("Senha Invalida");
			input = sc.nextInt();
		}
		System.out.println("Acesso Permitido");
		sc.close();
	}

}
