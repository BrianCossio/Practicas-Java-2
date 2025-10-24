package mains;

import java.util.Scanner;

import menues.AuthMenu;
import menues.JuegosMenu;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		AuthMenu aMenu = new AuthMenu(sc);
		aMenu.start();
		
		JuegosMenu jMenu = new JuegosMenu(sc);

		jMenu.start();
	}

}
