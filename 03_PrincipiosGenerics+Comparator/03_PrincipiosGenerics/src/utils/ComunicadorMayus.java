package utils;

import java.util.Scanner;

public class ComunicadorMayus extends Comunicador {

	private Scanner sc;
	
	
	
	public ComunicadorMayus() {
		this.sc = new Scanner(System.in);
	}

	@Override
	public void enviar(String msj) {
		System.out.println(msj.toUpperCase());
		
	}

	@Override
	public String recibir() {
		return sc.next();
	}

}
