package model;

public class ContoCorrente {
	private String nomeTitolare;
	private String numeroConto;
	private double saldo;
	public ContoCorrente(String nomeTitolare, String numeroConto, double saldo) {
		this.nomeTitolare = nomeTitolare;
		this.numeroConto = numeroConto;
		this.saldo = saldo;
	}
	public void deposito(double importo) {
		if(!error(importo)) {
			this.saldo = this.saldo+importo;			
		}else {
			System.err.println("la transazione non è andata a buon fine");
		}
	}
	
	public void prelievo(double importo) {
		if(!error(importo)) {
			this.saldo = this.saldo-importo;			
		}else {
			System.err.println("la transazione non è andata a buon fine");
		}
	}
	
	public void stampaSaldo() {
		System.out.println(this.saldo);
	}
	
	public boolean error(double importo) {
		if(importo <= 0) {
			return true;
		}else if(importo > this.saldo){
			return true;
		}
		return false;
	}
	
	public String getNumeroConto() {
		return numeroConto;
	}
	public String toStirng () {
		return "Titolare : "+this.nomeTitolare+" numero conto : "+this.numeroConto;
	}
	
	public String getNomeTitolare() {
		return nomeTitolare;
	}
}
