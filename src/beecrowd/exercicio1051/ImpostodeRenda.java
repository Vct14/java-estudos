package beecrowd.exercicio1051;
import java.util.Scanner;

class ImpostodeRenda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double Renda, imposto = 0;
		double porcent = 0;
		
		Renda = sc.nextDouble();
		
		if (Renda >= 0 && Renda <= 2000.00) {
			porcent = 0;
			porcent = (porcent / 100.00);
			imposto = (Renda - 2000) * porcent;
			System.out.println("Isento");
		}
			else {
				if (Renda >= 2000.01 && Renda <= 3000.00) {
					porcent = 8;
					porcent = (porcent / 100.00);
					imposto = (Renda - 2000) * porcent;
				}
				else if (Renda >= 3000.01 && Renda <= 4500.00) {
					porcent = 18;
					porcent = (porcent / 100.00);
					imposto = (Renda - 3000) * porcent;
					imposto = imposto + 80;
				}
				else if (Renda > 4500.00) {
					porcent = 28;
					porcent = (porcent / 100.00);
					imposto = (Renda - 4500.00) * porcent;
					imposto = imposto + 350;
					}
				System.out.printf("R$ %.2f%n", imposto);
		}
		
		
	}

}
