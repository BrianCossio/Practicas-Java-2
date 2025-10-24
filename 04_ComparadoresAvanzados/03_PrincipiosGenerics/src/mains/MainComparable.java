package mains;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import comparators.ComparadorDePerrosPorNombre;
import comparators.ComparadorPerrosPorApellido;
import models.Perro;

public class MainComparable {
	public static void main(String[] args) {

		Perro perrin1 = new Perro("Pepe","Lounin", 10);
		Perro perrin3 = new Perro("Firu","Saltarin", 55);
		Perro perrin2 = new Perro("Chicho","Saltarin", 41);
		Perro perrin4 = new Perro("Pippo","Buenon", 7);
		
		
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
		
		Comparator<Perro> compiNombre;
		compiNombre = new ComparadorDePerrosPorNombre();
		
		perros.sort(compiNombre);
		System.out.println("Listadin (Nombre)::");
		for (Perro perro : perros) {
			System.out.println(perro);
		}
		
		Comparator<Perro> compiInv = compiNombre.reversed();
		perros.sort(compiInv);
		//perros.sort(compi.reversed());
		System.out.println("Listadin (Nombre Desc)::");
		for (Perro perro : perros) {
			System.out.println(perro);
		}
		
		Comparator<Perro> compApellido = new ComparadorPerrosPorApellido();
		perros.sort(compApellido);
		
		System.out.println("Listadin (Apellido )::");
		for (Perro perro : perros) {
			System.out.println(perro);
		}
		
		Comparator<Perro> compMixto = compApellido
				.thenComparing(compiNombre);
		
		
		perros.sort(compMixto);

		System.out.println("Listadin (Apellido y nombre )::");
		for (Perro perro : perros) {
			System.out.println(perro);
		}
		
		
		
		
		
		
		
		
		
		
	}
}
