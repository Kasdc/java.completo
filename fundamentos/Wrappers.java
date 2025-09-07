package fundamentos;

public class Wrappers {
	
	public static void main(String[] args) {
		

		
		
		
		// funcoes para tranformar tipos primitivos em objetos
		
		Byte b = 100;
		Short s = 1000;	
		Integer i = 10000;
		Long l = 100000L;
		
//		System.out.print("Digite um numero inteiro: ");
//		Integer i = Integer.parseInt(entrada.next()); 
//		Integer = int tranforma a string em valor inteiro
		
		System.out.println(b.byteValue());
		System.out.println(s.toString());
		System.out.println(l.toString());
		System.out.println(i * 3);
		System.out.println(l / 3 );
		
		Float f = 123.10F;
		System.out.println(f);
		
		Double d = 1234.5678;
		System.out.println(d);
		
		
		Boolean bo =  Boolean.parseBoolean("true");
		System.out.println(bo);
		System.out.println(bo.toString().toUpperCase());
		
		Character c = '#' ;
		System.out.println(c + "...".toString());
		

	}
}
 