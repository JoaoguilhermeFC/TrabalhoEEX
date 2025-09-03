package exercicios;

import java.util.Scanner;

public class ExercicioUm {

	public static void main(String[] args) {
		double [] notas = new double[5];
		int op;
		double media =0,soma = 0,qtda=0,maior=0,menor=0,cont=1;
		Scanner scanner = new Scanner(System.in);
		do {
			media=0;
			soma=0;
			for(int i=0; i<=4;i++) {
				System.out.println("Digite a "+(i+1)+ " nota:");
				notas[i]= scanner.nextDouble();
				soma += notas[i];
				media= soma/(notas.length);
				if(cont==1) {
					maior=notas[i];
					menor=notas[i];
				}
				if(notas[i]>=maior) {
					maior=notas[i];
				}
				if(notas[i]<=menor) {
					menor=notas[i];
				}
				cont++;
			}
			System.out.println("A media do aluno foi: "+media);
			System.out.println("\n\nDeseja continuar inserindo aluno 1(sim), 2(nao)");
			op=scanner.nextInt();
			if(media>7) {
				qtda++;
			}
		}while(op==1);
		
		System.out.println("A quantidade de alunos aprovados e: " + qtda);
		System.out.println("A maior nota e: "+maior+" e a menor nota e: "+menor);
	}

}
