package menues;

import java.util.Scanner;

import interfaces.MenuIniciable;
import models.Usuario;

public class MenuPuntos  implements MenuIniciable{

	private Usuario usu;
	private Scanner sc;		
	
	public MenuPuntos(Usuario usu, Scanner sc) {
		this.usu = usu;
		this.sc = sc;
	}

	@Override
	public void start() {
		
		System.out.println("Hola tenes " + usu.getPuntos());
		System.out.println("Elegi");
		System.out.println("1 - Consejo millonario 30 puntos");
		
		int opcion = sc.nextInt();
		
		if( opcion ==1 ) {
			usu.addPuntos(-30);
			System.out.println("Al que madruga dios lo ayuda");
		}
		
	}

}
