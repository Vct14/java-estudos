package beecrowd.exercicio1049;
import java.util.Scanner;

public class Animal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String Palavra1 = sc.next();
		String Palavra2 = sc.next();
		String Palavra3 = sc.next();
		String PalavraChave = "";
		sc.close();
		
		if (Palavra1.equals ("vertebrado")) {
			 if (Palavra2.equals ("ave")) {
				 if (Palavra3.equals ("carnivoro")) {
					PalavraChave = "aguia";
				}
				else if (Palavra3.equals ("onivoro")) {
					PalavraChave = "pomba";
				}
			}
			if (Palavra2.equals("mamifero")) {
				if (Palavra3.equals ("onivoro")) {
					PalavraChave = "homem";
				}
				else if (Palavra3.equals ("herbivoro")) {
					PalavraChave = "vaca";
				}
			}
		}
		else if (Palavra1.equals ("invertebrado")) {
			 	if (Palavra2.equals ("inseto")) {
					if (Palavra3.equals("hematofago")) {
						PalavraChave = "pulga";
				}
				else if (Palavra3.equals("herbivoro")) {
					PalavraChave = "lagarta";
				}
			}
			else if (Palavra2.equals ("anelideo")) {
					if (Palavra3.equals("hematofago")) {
						PalavraChave = "sanguessuga";
				}
			}
			 if (Palavra3.equals("onivoro")) {
				 PalavraChave = "minhoca";
			}
		}
		
		System.out.println(PalavraChave);
	}

}
