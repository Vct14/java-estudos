package beecrowd.exercicio1061;
import java.util.Scanner;


public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		sc.useDelimiter("[\\s:]+");
		
		int Inicio, Fim, duracao;
		int W, X, Y, Z, Resto;
		int W2, X2, Y2, Z2;
		int W1, X1, Y1, Z1;
		
		
		System.out.print("Dia ");
		W1 = sc.nextInt();
		X1 = sc.nextInt();
		Y1 = sc.nextInt();
		Z1 = sc.nextInt();
		
		System.out.print("Dia ");
		W2 = sc.nextInt();
		X2 = sc.nextInt();
		Y2 = sc.nextInt();
		Z2 = sc.nextInt();
		
		 Inicio = (W1 * 86400) + (X1 * 3600) + (Y1 * 60) + Z1;
		 Fim = (W2 * 86400) + (X2 * 3600) + (Y2 * 60) + Z2;
		
		 duracao = Fim - Inicio;
		
		W = duracao / 86400;
		Resto = duracao % 86400;
		
		X = Resto / 3600;
		Resto = Resto % 3600;
		
		Y = Resto / 60;
		Resto = Resto % 60;
		
		Z = Resto / 1;
		
	    System.out.printf("%d dia(s)%n", W);
		System.out.printf("%d hora(s)%n", X);
		System.out.printf("%d minuto(s)%n", Y);
		System.out.printf("%d segundo(s)%n", Z);

		
		sc.close();
	}

}
