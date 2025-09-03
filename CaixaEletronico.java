package fag;

import java.util.Locale;
import java.util.Scanner;
import java.text.NumberFormat;
public class CaixaEletronico {

	public static void main(String[] args) {
		
		int ope, senha=3511,ten;
		int teste;
		double saldo = 0, dep = 0, saque = 0,saqued=500;
		Scanner caixa = new Scanner(System.in);
		NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("pt","BR"));
		for(ten=0;ten<=2;ten++)
		{
		System.out.println("Insira a senha.");
		teste=caixa.nextInt();
		if(teste!=senha)
		{
			if(ten==2)
			{
				System.out.println("Maximo de tentativas excedidas\n");
				break;
			}
			System.out.println("Tente novamente!");
		}else {
		
		System.out.println("Escolha uma das opcoes a baixo.");
		 
		System.out.println("1. Consultar saldo");
		System.out.println("2. Depositar dinheiro");
		System.out.println("3. Sacar dinheiro");
		System.out.println("4. Sair");
		 
		ope = caixa.nextInt();
		while(ope!=4)
		{
			if(ope==1)
			{
				formatter.setGroupingUsed(false);
				System.out.println("Seu saldo atual e: \nR$ "+formatter.format(saldo));
			}else if(ope==2)
			{
				System.out.println("Informe o valor do deposito: ");
				dep= caixa.nextDouble();
				if(dep<=0)
				{
					System.out.println("ERRO: Insira um valor valido!\n");
				}else {
					saldo=depositar (saldo, dep); 
				}
				 System.out.println("Seu saldo atual e: \nR$ "+formatter.format(saldo));
			 }else if(ope==3)
			 {
				 System.out.println("Informe o valor do saque: \n");
				 saque=caixa.nextDouble();
				 
				 if((saqued - saque)<0||saque>saldo||saque<=0)
				 {
					 if (saque>saldo)
					 {
					 System.out.println("ERRO: Saldo Insuficiente!\n");
					 }
					 if((saqued - saque)<0)
					 {
					 System.out.println("ERRO: Valor de saque diario atingido!\n");
					 }
					 if (saque<=0)
					 {
					 System.out.println("ERRO: Insira um valor de saque valido!\n");
					 }
				 }else {
					 saldo=sacar (saldo, saque);
					 saqued-=saque;
				 }
				 
				 System.out.println("Seu saldo atual e: \nR$ "+formatter.format(saldo));
			 }else
			 {
				System.out.println("ERRO: Insira uma operacao valida!\n");
			 }
				System.out.println("Escolha uma das opcoes a baixo.");
	
				System.out.println("1. Consultar saldo");
				System.out.println("2. Depositar dinheiro");
				System.out.println("3. Sacar dinheiro");
				System.out.println("4. Sair");
			 
				ope = caixa.nextInt();
		 }
		
		System.out.println("Sessao finalizada."); 
		break;
		}
		}
	}
	public static double depositar(double saldo ,double depo)
	{
		saldo+=depo;
		return saldo;
	}
	public static double sacar(double saldo, double saque)
	{
		saldo-=saque;
		return saldo;
	}
}
