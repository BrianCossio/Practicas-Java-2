package mains;

import java.util.ArrayList;
import java.util.Scanner;

public class Main2 {

	public static void main(String[] args) {
		ArrayList listitaCaotica = new ArrayList();
		
		listitaCaotica.add("Hola");
		
		Scanner sc = new Scanner(System.in);

		listitaCaotica.add(sc);
		

		listitaCaotica.add(1);
		
		
		String a1 = (String) listitaCaotica.get(1);
		
		System.out.println(a1);
		
		
	}

}
