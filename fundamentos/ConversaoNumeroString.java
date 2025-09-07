package fundamentos;

public class ConversaoNumeroString {
	public static void main(String[] args) {
		Integer num1 = 10000;
		System.out.println(num1.toString().length());
		
		
		Integer num2 = 1000;
		System.out.println(Integer.toString(num2).length());
		
//		Long.toString(0)
//		Byte.toString(0)
//		Float.toString(0)
		
		
		System.out.println(("" + num1).length());
		System.out.println(("" + num2).length());
		
		
	}
}
