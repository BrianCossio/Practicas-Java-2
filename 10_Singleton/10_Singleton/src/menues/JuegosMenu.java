package menues;

import java.util.Scanner;

import interfaces.MenuIniciable;
import models.Usuario;

public class JuegosMenu implements MenuIniciable {

	private Scanner sc;
	private boolean continuar = true;

	public JuegosMenu(Scanner sc) {
		super();
		this.sc = sc;
	}

	public void start() {
		while (continuar) {
			System.out.println("Elija");
			int opcion = sc.nextInt();

			switch (opcion) {
			case 1 -> this.adivinarLetra();
			case 2 -> this.adivinarSuma();
			case 0 -> this.continuar = false;

			default -> System.out.println("Invalida");

			}

		}
	}

	private void adivinarSuma() {

	}

	private void adivinarLetra() {
		System.out.println("Con que letra empieza Jorge?");
		String letra = sc.next();

		if (letra.equalsIgnoreCase("j")) {
			System.out.println("Bien");
			Usuario wachin = Usuario.getInstance();
			wachin.addPuntos(100);

		}
	}

}
