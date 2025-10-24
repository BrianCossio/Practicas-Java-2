package mains;

import models.Perro;
import utils.AlternadorMagico;

public class Main2 {
	public static void main(String[] args) {

		AlternadorMagico alternador;
		alternador = new AlternadorMagico();
		
		alternador.setPrimario(new Perro("Pepin","", 10));
			
		alternador.setSecundario(alternador);
			
		int numero = (int)(Math.random() * 10);
		
		for(int i = 0 ; i<numero ; i++) {
			alternador.alternar();			
		}
		
		
		Perro p = (Perro) alternador.getActivo();
		
		System.out.println(p.getNombre());
	}
}
