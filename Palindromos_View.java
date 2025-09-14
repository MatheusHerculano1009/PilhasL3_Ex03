package view;

import javax.swing.JOptionPane;
import controller.PalindromosController;

public class Palindromos_View {

	public static void main(String[] args) {
		
		PalindromosController m = new PalindromosController();
		
		String palavra = JOptionPane.showInputDialog("Digite uma palavra e iremos verificar se ela é palíndroma: ");
		if (m.invertePalavra(palavra) == true) {
			JOptionPane.showMessageDialog(null,  "É um palíndromo!");
		}
		else {
			JOptionPane.showMessageDialog(null,  " Não é um palíndromo!");

		}

	}

}
