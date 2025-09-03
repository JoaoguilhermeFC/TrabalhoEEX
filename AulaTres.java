package fag;

import java.util.Scanner;

public class AulaTres {

	public static void main(String[] args) {
		double n1,n2,n3;
		for (int i = 1; i <= 3; i++) {
			Scanner scanner= new Scanner(System.in);
			System.out.println("\nNome: ");
			String nome = scanner.nextLine();
			System.out.println("Nota 1: ");
			n1 = scanner.nextDouble();
			System.out.println("Nota 2: ");
			n2 = scanner.nextDouble();
			System.out.println("Nota 3: ");
			n3 = scanner.nextDouble();
			
			//double mediad = media(n1,n2,n3);
			//apovacao(mediad);
			apovacao(media(n1,n2,n3));
		}
	}
	
	public static double media (double n1,double n2, double n3) {
		double soma = n1+n2+n3;
		double media = soma/3;
		System.out.println("Media: "+ media +"");
		return media;
	}
	public static void apovacao (double mediad) {
		if(mediad>=7.0) {
			System.out.println("Status: Aprovado");
		} else {
			System.out.println("Status: Reprovado");
		}
	}

}
