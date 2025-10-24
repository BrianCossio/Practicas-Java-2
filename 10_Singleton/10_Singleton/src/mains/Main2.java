package mains;

import factories.MenuFactory;
import interfaces.MenuIniciable;

public class Main2 {

	public static void main(String[] args) {

		MenuFactory factory = new MenuFactory();
		
		MenuIniciable menuLogin = factory.getMenuLogin();
		menuLogin.start();
		
		MenuIniciable menuJuego = factory.getMenuJuegos();
		menuJuego.start();
		
		var mnuPuntos = factory.getMenuPuntos();
		
		mnuPuntos.start();
		
		
		
		

	}

}
