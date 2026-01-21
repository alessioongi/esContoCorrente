package test;

import java.sql.SQLSyntaxErrorException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.ContoCorrente;

public class BancaTest {
	public static void main(String[] args) {
		test();
	}
	public static void test() {
Scanner sc = new Scanner(System.in);
		List<ContoCorrente> listaConti = new ArrayList<ContoCorrente>();
		boolean gira=true;
		
		while(gira) {
			System.out.println("1)crea nuovo conto\n"
					+ "2)entra dentro un conto\n"
					+ "3)lista conti\n"
					+ "0)esci\n");
			String scelta1= sc.nextLine();
			switch(scelta1) {
			case "1":
				ContoCorrente c = createConto();
				listaConti.add(c);
				break;
			case "2":
				System.out.println("inserisci il numero del conto");
//				sc.nextLine();
				String numeroConto = sc.nextLine();
				boolean contoTrovato=false;
				for(ContoCorrente cl : listaConti) {
					if(cl.getNumeroConto().equals(numeroConto)) {
						conto(cl);
						contoTrovato=true;
						break;
					}
				}
				if(!contoTrovato) {
					System.err.println("il numero del conto non è stato trovato");					
				}
				
				break;
			case "3":
				StampaConti(listaConti);
				break;
			case "0":
				gira=false;
				System.out.println("mo che te ne vai te rubiamo i soldi");
				break;
			default:
				System.err.println("impara a leggere");
				break;
			}
			
		}
	}
	
	public static ContoCorrente createConto() {
		Scanner sc = new Scanner(System.in); 
		System.out.println("inserisci il nome del titolare");
		String nome = sc.nextLine();
		System.out.println("inserisci il numero del conto");
		String numeroConto = sc.nextLine();
		System.out.println("inserisci il saldo del conto");
		double saldo = sc.nextDouble();
		ContoCorrente c = new ContoCorrente(nome, numeroConto, saldo);
		 return c;
	}
	
	public static void StampaConti (List<ContoCorrente> listaConti) {
		for(ContoCorrente c : listaConti) {
			System.out.println(c.toStirng());
		}
	}
	
	public static void conto(ContoCorrente c) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Benvenuto "+c.getNomeTitolare()+"\n");
		boolean gira = true;
		while(gira) {
			System.out.println("1)deposita\n"
					+ "2)preleva\n"
					+ "3)stampa saldo\n"
					+ "0)esci dal conto\n");
			String scelta=sc.nextLine();
			double importo=0;
			switch(scelta) {
			case "1" :
				System.out.println("scegli l'importo da depositare");
				 importo = sc.nextDouble();
				c.deposito(importo);
				sc.nextLine();
				break;
			case "2" : 
				System.out.println("scegli l'importo da prelevare");
				importo = sc.nextDouble();
				c.prelievo(importo);
				sc.nextLine();
				break;
			case "3" : 
				c.stampaSaldo();
				break;
			case "0" :
				System.out.println("alla prossima "+c.getNomeTitolare());
				gira=false;
				break;
			default :
				System.err.println("spero che non sia un vizio non riuscire a leggere e seguire le scrite del menu");
				break;
			}
		}
	}
}

