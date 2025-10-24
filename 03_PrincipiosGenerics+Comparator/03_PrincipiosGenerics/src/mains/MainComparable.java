package mains;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comparators.ComparadorDePerrosPorNombre;
import models.Perro;

public class MainComparable {
	public static void main(String[] args) {

		Perro perrin1 = new Perro("Pepe", 10);
		Perro perrin2 = new Perro("Chicho", 41);
		Perro perrin3 = new Perro("Firu", 55);
		Perro perrin4 = new Perro("Pippo", 7);
		
		
		List<Perro> perros = new ArrayList<Perro>();

		perros.add(perrin1);
		perros.add(perrin2);
		perros.add(perrin3);
		perros.add(perrin4);

		Perro perroMax = Collections.max(perros);
		Perro perroMin = Collections.min(perros);

		System.out.println(perroMax);
		System.out.println(perroMin);
		
		System.out.println("Listadin::");
		perros.sort(null);
		
		for (Perro perro : perros) {
			System.out.println(perro);
		}
		
		ComparadorDePerrosPorNombre compi;
		compi = new ComparadorDePerrosPorNombre();
		
		perros.sort(compi);
		System.out.println("Listadin (Nombre)::");
		for (Perro perro : perros) {
			System.out.println(perro);
		}
		
		
		
	}
}
