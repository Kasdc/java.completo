package fundamentos;

public class TipoString {
	public static void main(String[] args) {
		System.out.println("Olá pessoal".charAt(2));
		
		String s = "Boa tarde";
//		s= s.toUpperCase();
		System.out.println(s.concat("!!!"));
		System.out.println(s + ("!!!"));
		System.out.println(s.startsWith("Boa"));
		System.out.println(s.toUpperCase().endsWith("TARDE"));
		System.out.println(s.toLowerCase().startsWith("boa"));
		System.out.println(s.length());
		System.out.println(s.equals("boa tarde"));
		System.out.println(s.equalsIgnoreCase("boa tarde"));
		
		
		var nome = "Pedro";
		var sobrenonme = "Santos";
		var idade = 33;
		var salario = 12345.987;
		System.out.println("Nome "+ nome + 
				"\nSobrenome: " + sobrenonme + 
				"\nIdade: " + idade + 
				"\nSalario: " + salario );

		System.out.printf
		("Nome: %s %s tem %d anos e ganha %.2f", nome, sobrenonme, idade, salario);
		
		String frase = String.format
				("\nNome: %s %s tem %d anos e ganha %.2f", nome, sobrenonme, idade, salario);
		System.out.println(frase);
		
		
	}
}
