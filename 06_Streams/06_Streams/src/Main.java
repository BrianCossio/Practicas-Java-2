import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

	public static void main(String[] args) {

		List<String>nombre =  List.of("Pepe","Mariela","Gabriel","Marcos",
				"Juan","Sofia","Noelia");
		
		Predicate<String> empiezaM = s-> s.startsWith("M");
		
		List<String> filtrada = nombre.stream()
			.filter(empiezaM)
			.toList();


		System.out.println(nombre);
		System.out.println(filtrada);
		
		
		Consumer<String> mostrar = (s)->System.out.println(s);
		
		Comparator<String> alfa = (s1,s2)->s1.compareToIgnoreCase(s2);
		
		Function<String, String> mayus = (s)-> s.toUpperCase();
		
		nombre.stream()
		.sorted(alfa)
		.map(mayus)
		.forEach(mostrar);
		
		
		
	}

}
