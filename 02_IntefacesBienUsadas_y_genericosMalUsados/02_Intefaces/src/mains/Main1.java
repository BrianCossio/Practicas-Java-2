package mains;

import intefaces.Pesable;
import models.BotellaDeAgua;
import models.Perro;
import utils.Balanza;

public class Main1 {

	public static void main(String[] args) {

		
		Pesable pesable1 = new Perro("Pippo", 18);
		
		pesable1.getPesoEnGr();
		pesable1.getPesoEnMg();
		
		BotellaDeAgua bo = new BotellaDeAgua(20);
		
		Balanza bal = new Balanza();
		
		Pesable masPesado = bal.getMasPesado(pesable1, bo);
		String a;

	}

}
