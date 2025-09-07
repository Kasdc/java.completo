package controle;

import javax.swing.JOptionPane;

public class Ex01 {
	public static void main(String[] args) {
		
		String stringNum = JOptionPane.showInputDialog
			(null,"Informe um numero para saber se ele e par: ", "Entrada de Dados", JOptionPane.QUESTION_MESSAGE);
		
		int num = Integer.parseInt(stringNum);
		
		
		if (num >= 0 && num <= 10 ) {
			if (num % 2 == 0 ) {
				JOptionPane.showMessageDialog
				(null, "O número digitado é PAR", "PAR OU IMPAR", JOptionPane.INFORMATION_MESSAGE);
			}else 
				JOptionPane.showMessageDialog
				(null, "O número digitado é IMPAR", "PAR OU IMPAR", JOptionPane.INFORMATION_MESSAGE);
			
		}
	}
}
