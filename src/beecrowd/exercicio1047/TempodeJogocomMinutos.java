package beecrowd.exercicio1047;
import java.util.Scanner;

public class TempodeJogocomMinutos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int Total, HrI, MinI, HrF,Horas ,Minutos;
		int MinF, inicial, fim, duracao;
		
		 HrI = sc.nextInt();
		 MinI = sc.nextInt();
		 HrF = sc.nextInt();
		 MinF = sc.nextInt();
		sc.close();
		
		 inicial = (HrI * 60) + MinI;
		 fim = (HrF * 60) + MinF;
		
		if (fim <= inicial) {
			duracao = 24 * 60;
			duracao = (fim + duracao) - inicial;
		}
		else {
			duracao = fim - inicial;
		}
		Horas = duracao / 60;
		Minutos = duracao % 60;
		System.out.println("O JOGO DUROU " + Horas + " HORA(S) E " + Minutos + " MINUTOS(S)");
	}

}
