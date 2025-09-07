package fundamentos.operadores;

public class DesafioAritimeticos {
	public static void main(String[] args) {

//		int a = 3 * 4 - 10;
//		int b = (int) Math.pow(a, 3);
//		double c = Math.pow(a, 3);
//		
//		
//		System.out.println(a);
//		System.out.println(b);
//		System.out.println(c);

		// --- Termo 1 (lado esquerdo da subtração) ---
		double numA = Math.pow(6 * (3 + 2), 2);
		double denA = 3 * 2;
		double supA = numA / denA;
		System.out.println(supA);

		// --- Termo 2 (lado direito da subtração) ---
		double numB = (1 - 5) * (2 - 7);
		double denB = 2;
		double supB = Math.pow((numB / denB), 2);
		System.out.println(supB);
		
		double superior = Math.pow(supA - supB, 3);
		System.out.println(superior);

		double inferior = Math.pow(10, 3);
		System.out.println(inferior);
		
		double resultado = superior / inferior;		
		System.out.println("O resultado da expressão é: " + resultado);

	}
}