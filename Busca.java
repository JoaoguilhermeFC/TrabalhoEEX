package exercicios;
import java.util.Scanner;
public class Busca {

	public static void main(String[] args) {
	Scanner leitura = new Scanner(System.in);
	String nome;
	String[] nomes = {"jonas","douglas","valdomiro","pedro"};
	System.out.println("Informe o nome: ");
	nome = leitura.nextLine();
	String nomesm = nome.toLowerCase();
	for(int i = 0;i<nomes.length;i++) {
		if(nomesm.equals(nomes[i])) {
			System.out.println("Nome encontrado na posicao: "+i);
		}else {
			System.out.println("Nome não encontrado na posicao: "+i);
		}
	}
	}

}
