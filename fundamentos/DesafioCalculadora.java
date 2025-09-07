package fundamentos;

import java.util.Scanner;

public class DesafioCalculadora {
	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		System.out.println("Digite o primeiro numero: ");
		double num1 = entrada.nextDouble();

		System.out.println("Digite o segundo numero: ");
		double num2 = entrada.nextDouble();

		System.out.println("Digite a operacao: ");
		String operador = entrada.next();

		System.out.printf("%.2f %s %.2f = x ", num1, operador, num2);

		var resultado = "+".equals(operador) ? num1 + num2 : 0;
		
		System.out.println(resultado);

		entrada.close();
	}
}
