package comparators;
import java.util.Comparator;

import models.Perro;

/**
 * Es un comparador que compara perros por nombre alfabeticamente
 * de manera creciente
 * @author Profe Niglio
 *
 */
public class ComparadorDePerrosPorNombre 
	implements Comparator<Perro>  {

	/**
	 * Compara dos perros para ser ordenados alfabeticamente
	 * @param p1 primer perro a comparar
	 * @param p2 Segundo perro a comparar
	 * @return positivo si: p1 > p2
	 * negativo si: p1 < p2
	 * cero si : p1 == p2
	 */
	@Override
	public int compare(Perro p1, Perro p2) {

		String nombre1 = p1.getNombre();
		String nombre2 = p2.getNombre();
		
		
		return nombre1.compareToIgnoreCase(nombre2);
		
		
	}

}
