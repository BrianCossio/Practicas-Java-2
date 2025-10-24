package comparators;
import java.util.Comparator;

import models.Perro;

public class ComparadorDePerrosPorNombre 
	implements Comparator<Perro>  {

	@Override
	public int compare(Perro p1, Perro p2) {

		String nombre1 = p1.getNombre();
		String nombre2 = p2.getNombre();
		
		
		return nombre1.compareToIgnoreCase(nombre2);
	}

}
