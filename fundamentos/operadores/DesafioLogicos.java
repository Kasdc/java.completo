package fundamentos.operadores;

public class DesafioLogicos {
	public static void main(String[] args) {

		// Trabalho na terça (Vou F)
		// Trabalho na quinta (V ou F)

		boolean trabalhol = true ;
		boolean trabalho2 = true ;

		boolean comprouTV50 = trabalhol && trabalho2;
		boolean comprouTV32 = trabalhol ^ trabalho2;
		boolean comprouSorvete = trabalhol || trabalho2;

		// Operador Unário!
		boolean maisSaudavel = comprouSorvete;

		System.out.println("Comprou TV 50\"?" + comprouTV50);
		System.out.println("Comprou TV 32\"?" + comprouTV32);
		System.out.println("Comprou Sorvete?" + comprouSorvete);
		System.out.println("Mais saudável?" + maisSaudavel);
	}
}