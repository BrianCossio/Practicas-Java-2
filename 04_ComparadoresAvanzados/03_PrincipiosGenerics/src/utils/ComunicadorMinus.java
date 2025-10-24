package utils;

import java.util.Scanner;

public class ComunicadorMinus extends Comunicador {

	private Scanner sc;
	
	
	
	public ComunicadorMinus() {
		this.sc = new Scanner(System.in);
	}

	@Override
	public void enviar(String msj) {
		System.out.println(msj.toLowerCase());
		
	}

	@Override
	public String recibir() {
		return sc.next();
	}

}
