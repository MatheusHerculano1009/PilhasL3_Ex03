package controller;

import Pilha_Matheus.Pilha;

public class PalindromosController {

	public PalindromosController() {
		super();
	}
	
	public Boolean invertePalavra(String palavra) {
		Pilha p = new Pilha();
		String vetor[] = palavra.split("");
		int tamanho = vetor.length;
		for (int i = 0; i < tamanho; i++) {
			p.Push(vetor[i]);
		}
		String invertida = "";
		while (!p.isEmpty()) {
			try {
				String letra = p.Pop();
				invertida += letra;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		 return comparaPalavras(palavra, invertida);

	}
	
	public boolean comparaPalavras(String palavra, String invertida) {
		if (palavra.equals(invertida)) {
			return true;
		}
		return false;
	}
	
}

