package test;

import model.ContoCorrente;

public class ContoTest {
	public static void main(String[] args) {
		ContoCorrente c = new ContoCorrente("Mauro Bogliaccino","45a46", 45213);
		
		c.deposito(1246.46);
		c.stampaSaldo();
		c.prelievo(16);
		c.deposito(-15654);
		c.stampaSaldo();
	}
}
