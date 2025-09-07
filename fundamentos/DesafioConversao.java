package fundamentos;

import java.util.Scanner;

public class DesafioConversao {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("Digite o primeiro salario: "); // Mostra texto console
		String salarioString1 = entrada.next(); // armazena o imput do tipo string
		String salarioStringFormatado1 = salarioString1.replace(",", "."); // altera , por .
		double salarioDouble1 = Double.parseDouble(salarioStringFormatado1); // altera string por double

		System.out.println("Digite o segundo salario: "); // Mostra texto console
		String salarioString2 = entrada.next(); // armazena o imput do tipo string
		String salarioStringFormatado2 = salarioString2.replace(",", "."); // altera , por .
		double salarioDouble2 = Double.parseDouble(salarioStringFormatado2); // altera string por double

		System.out.println("Digite o primeiro salario: "); // Mostra texto console
		String salarioString3 = entrada.next(); // armazena o imput do tipo string
		String salarioStringFormatado3 = salarioString3.replace(",", "."); // altera , por .
		double salarioDouble3 = Double.parseDouble(salarioStringFormatado3); // altera string por double

		double soma = salarioDouble1 + salarioDouble2 + salarioDouble3;
		double media = soma / 3;
		System.out.println("A soma desses salarios é R$" + soma);
		System.out.println("A media desses salario é R$" + media);

		entrada.close();
	}
}
