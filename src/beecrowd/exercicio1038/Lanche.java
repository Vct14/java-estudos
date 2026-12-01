package beecrowd.exercicio1038;
import java.util.Scanner;

public class Lanche {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc = new Scanner(System.in);
		
		int Code, Quant;
		double preco = 0, Total;
		 
		Code = sc.nextInt();
		Quant = sc.nextInt();
		sc.close();
		
		switch(Code){
		case 1:
			preco = 4;
			break;
		case 2:
			preco = 4.50;
			break;
		case 3:
			preco = 5.00;
			break;
		case 4: 
			preco = 2.00;
			break;
		case 5:
			preco = 1.50;
			break;
			
		default:
			if (Code <= 0 || Code > 5 ) {
				return;
				
			}
			
			break;
		}
		
		Total = preco * Quant;
		System.out.printf("Total: R$ %.2f%n", Total);
		
	}

}
