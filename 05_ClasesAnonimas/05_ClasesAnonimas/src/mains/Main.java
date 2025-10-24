package mains;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

	public static void main(String[] args) {

		List<String> palabras1 = List.of("Hola", "Pepe", "Animal", "Cocodrilo", "Gabriel", "Oso");

		List<String> palabras = new ArrayList<String>(palabras1);

		Comparator<String> compCantLetras = new Comparator<String>() {

			@Override
			public int compare(String o1, String o2) {
				return o1.length() - o2.length();
			}
		};
		Comparator<String> compCantLetrasInv = new Comparator<String>() {

			@Override
			public int compare(String o1, String o2) {
				return compCantLetras.compare(o1, o2) * -1;
			}
		
		};

		palabras.sort(compCantLetras);

		//Inicio clase anonima
		Predicate<String> prediMayor4 = new Predicate<String>() {
			
			@Override
			public boolean test(String t) {
				return t.length() > 4;
			}
		};
		//Fin clase anonima
		
		boolean cumple = prediMayor4.test("Holaaaa");
		
		palabras.removeIf(prediMayor4);

		//Inicio clase anonima
		Consumer<String> mostrar = new Consumer<String>() {
			
			@Override
			public void accept(String t) {
				System.out.println("Palabra:" + t.toUpperCase());
				System.out.println("Longitud:" + t.length());
				System.out.println("---------------");
				
			}
		};		
		//Fin clase anonima
		
		mostrar.accept("Que ondaaaa????!");
		


		palabras.forEach(mostrar);


		//Inicio clase anonima
		Function<String, Integer> cuantasLetras = new Function<String, Integer>() {
			
			@Override
			public Integer apply(String t) {
				return t.length();
			}
		};
		//Fin clase anonima
		
		
		int letras = cuantasLetras.apply("Holaa");
		
		System.out.println("Letras: "+letras);

		Comparator<String > compCantLetrasV2 = 
				Comparator.comparing(cuantasLetras);
		
		
		
	}

}
