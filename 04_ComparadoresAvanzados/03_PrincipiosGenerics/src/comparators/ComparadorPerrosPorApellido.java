package comparators;

import java.util.Comparator;

import models.Perro;

public class ComparadorPerrosPorApellido 
implements Comparator<Perro>{

	@Override
	public int compare(Perro o1, Perro o2) {
		
		String apellido1 = o1.getApellido();
		String apellido2 = o2.getApellido();
		
		
		return apellido1.compareToIgnoreCase(apellido2);
	}

}
