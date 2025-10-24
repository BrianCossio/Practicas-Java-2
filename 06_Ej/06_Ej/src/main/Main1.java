package main;

import java.util.function.Function;
import java.util.function.Predicate;

import models.Persona;
import models.Rectangulo;

public class Main1 {

	public static void main(String[] args) {

		/*
		 * Crear un predicate que evalue si una persona es mayor de edad o mide mas de
		 * dos metros
		 */

		Predicate<Persona> prediMayor = new Predicate<Persona>() {

			@Override
			public boolean test(Persona t) {
				return t.getEdad() >= 18;
			}
		};

		Predicate<Persona> prediEsAlto = new Predicate<Persona>() {

			@Override
			public boolean test(Persona t) {
				return t.getAltura() > 2;
			}
		};

		Predicate<Persona> prediMixto = prediMayor.or(prediEsAlto);

		Predicate<Persona> prediMixtoAnon = new Predicate<Persona>() {

			@Override
			public boolean test(Persona t) {
				return t.getAltura() > 2 || t.getEdad() >= 18;
			}
		};

		Function<Persona, Rectangulo> persToRect = new Function<Persona, Rectangulo>() {

			@Override
			public Rectangulo apply(Persona p) {
				double alturaRec = p.getAltura();
				Double baseRec = p.getPeso();
				
				Rectangulo r = new Rectangulo(baseRec,alturaRec);

				return r;
			}
		};

		
		Persona pepe = new Persona(1.72, 21, 73.1);
		
		System.out.println(pepe);
		Rectangulo recty = persToRect.apply(pepe);
		
		System.out.println(recty);
		
	}

}
