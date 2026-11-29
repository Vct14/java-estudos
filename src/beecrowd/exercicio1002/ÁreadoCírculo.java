package beecrowd.exercicio1002;
import java.util.Scanner;

public class ÁreadoCírculo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		double R = sc.nextDouble();
		sc.close();
		
		double N;
		double area = (double) (N = 3.14159) * Math.pow(R, 2);
		
		System.out.printf("A=%.4f%n", area);
		
	}

}
