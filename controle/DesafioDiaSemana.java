package controle;

import javax.swing.JOptionPane;

public class DesafioDiaSemana {
	public static void main(String[] args) {

		String dia = JOptionPane.showInputDialog("Digite o dia da semana");
		JOptionPane.showMessageDialog(null, dia);

		if (dia.toLowerCase().equals("domingo")) {
			JOptionPane.showMessageDialog(null, "VOCÊ ESTÁ NO DIA 1 DA SEMANA");
		} else if (dia.toLowerCase().equals("segunda")) {
			JOptionPane.showMessageDialog(null, "VOCÊ ESTÁ NO DIA 2 DA SEMANA");
		} else if (dia.toLowerCase().equals("terça")) {
			JOptionPane.showMessageDialog(null, "VOCÊ ESTÁ NO DIA 3 DA SEMANA");
		} else if (dia.toLowerCase().equals("quarta")) {
			JOptionPane.showMessageDialog(null, "VOCÊ ESTÁ NO DIA 4 DA SEMANA");
		} else if (dia.toLowerCase().equals("quinta")) {
			JOptionPane.showMessageDialog(null, "VOCÊ ESTÁ NO DIA 6 DA SEMANA");
		} else if (dia.toLowerCase().equals("sexta")) {
			JOptionPane.showMessageDialog(null, "VOCÊ ESTÁ NO DIA 7 DA SEMANA");
		} else if (dia.toLowerCase().equals("sábado")) {
			JOptionPane.showMessageDialog(null, "VOCÊ ESTÁ NO DIA 7 DA SEMANA");
		} else {
			JOptionPane.showMessageDialog(null, "DIA INVÁLIDO");
		}

	}
}
