package factories;

import java.util.Scanner;

import interfaces.MenuIniciable;
import menues.AuthMenu;
import menues.JuegosMenu;
import menues.MenuPuntos;
import models.Usuario;

public class MenuFactory {
	
	private Scanner sc;
	
	public Scanner getScanner() {
		if (sc == null) {
			sc = new Scanner(System.in);
		}
		return sc;
	}
	
	public MenuIniciable getMenuLogin() {
		
		return new AuthMenu(this.getScanner());
	}
	
	public MenuIniciable getMenuJuegos() {
		return new JuegosMenu(this.getScanner());
	}
	
	public MenuIniciable getMenuPuntos() {
		return new MenuPuntos(
				Usuario.getInstance(), 
				this.getScanner());
	}

}
