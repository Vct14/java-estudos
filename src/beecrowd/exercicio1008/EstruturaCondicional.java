package beecrowd.exercicio1008;
import java.util.Scanner;

public class EstruturaCondicional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int Hora;
		
		Hora = sc.nextInt();
		sc.close();
		
		if (Hora < 12) {
			System.out.println("Bom dia");			
		}
		else if (Hora < 18) {
			System.out.println("Boa tarde");				
		}
	    else {			
	    	System.out.println("Boa noite");
		}
			
	
	
	}

}
