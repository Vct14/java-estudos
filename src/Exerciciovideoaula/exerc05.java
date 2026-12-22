package Exerciciovideoaula;

import java.util.Scanner;

public class exerc05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
	
		int X = sc.nextInt();
		
		int soma = 0;
		while (X != 0) {
			soma += X;
			X = sc.nextInt();
		}
	
		System.out.println(soma);
		sc.close();
	}

}
