package beecrowd.exercicio1048;
import java.util.Scanner;

public class AumentodeSalário {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double Salario,nvSalario = 0,Reajuste = 0, PReajuste = 0;
		
		Salario = sc.nextDouble();
		sc.close();
		
		if (Salario <= 400.00) {
			PReajuste = 15;
			Reajuste = (Salario * PReajuste) / 100; 
			nvSalario = Salario + Reajuste;
		}
		else if (Salario >= 400.01 && Salario < 800.00) {
			PReajuste = 12;
			Reajuste = (Salario * PReajuste) / 100;
			nvSalario = Salario + Reajuste;
		}
		else if (Salario >=  800.01 && Salario <= 1200.00) {
			PReajuste = 10;
			Reajuste = (Salario * PReajuste) / 100;
			nvSalario = Salario + Reajuste;
		}
		else if (Salario >= 1200.1 && Salario <= 2000.00){
			PReajuste = 7;
			Reajuste = (Salario * PReajuste) / 100;
			nvSalario = Salario + Reajuste;
		}
		else  {
			PReajuste = 4;
			Reajuste = (Salario * PReajuste) / 100;
			nvSalario = Salario + Reajuste;
		}
		
		
	    System.out.printf("Novo salario: %.2f%n", nvSalario);
		System.out.printf("Reajuste ganho: %.2f%n", Reajuste);
		System.out.println("Em percentual: " + (int)PReajuste + " %");
	}

}

