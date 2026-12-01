package Exerciciovideoaula;
import java.util.Scanner;

public class exer04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int X = sc.nextInt();
		sc.close();
		
		String dia;
		
		if (X == 1) {
			dia = "segunda";
		}
		else if (X == 2) {
			dia = "terca";
		}
		else if (X == 3){
			dia = "quarta";
		}	
		else if (X == 4){
			dia = "quinta";
		}
		else if (X == 5){
			dia = "sexta";
		}
		else if (X == 6){
			dia = "sabado";
		}
		else if (X == 7){
			dia = "domingo";
		}
		else {
			dia = "valor invalido";
		}
		
		System.out.println("Dia da semanda: " + dia);
		
	}

}
