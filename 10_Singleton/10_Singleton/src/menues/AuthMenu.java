package menues;

import java.util.Scanner;

import interfaces.MenuIniciable;
import models.Usuario;

public class AuthMenu implements MenuIniciable{

	private Scanner sc;

	public AuthMenu(Scanner sc) {
		super();
		this.sc = sc;
	}

	public void start() {
		
		System.out.println("Cual es tu nombre?");
		String nombre = sc.next();
		Usuario usu = Usuario.getInstance();
		
		usu.setNombre(nombre);
		
	}
}
