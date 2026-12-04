package mediaidade;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantas pessoas serão inseridas? ");
		int n = sc.nextInt();
		
		String[] nomes = new String[n];
		int[] idades = new int[n];
		double[] alturas = new double[n];
		
		for (int i=0; i<n; i++) {
			System.out.println("Dados da " + (i+1) + "ª pessoa");
			System.out.print("Nome: ");
			nomes[i] = sc.next();
			System.out.print("Idade: ");
			idades[i] = sc.nextInt();
			System.out.print("Altura: ");
			alturas[i] = sc.nextDouble();
		}
		
		double soma = 0.0;
		for (int i=0; i<n; i++) {
			soma = soma + alturas[i];
		}
		double mediaAlturas = soma / n;
		
		System.out.println();
		System.out.printf("Altura média: %.2f%n", mediaAlturas);
		
		int count = 0;
		for (int i=0; i<n; i++) {
			if (idades[i] < 16) {
				count = count + 1;
			}
		}
		
		double percent = count * 100.0 / n;
		System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", percent);
		
		for (int i=0; i<n; i++) {
			if (idades[i] < 16) {
				System.out.println(nomes[i]);
			}
		}
		
		sc.close();
		
	}

}

/*int i = 0: começa na posição zero.
- i++: passa para a próxima posição.
- i < n: determina até onde vai.
O for controla o valor de i, e o [i] utiliza esse valor para acessar a informação correspondente no vetor.

i escolhe a gaveta e [i] acessa o conteúdo dessa gaveta. */
