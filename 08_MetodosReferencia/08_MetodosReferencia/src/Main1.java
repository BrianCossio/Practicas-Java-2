import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Main1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in); 
		
		
		List<String> pepe = Stream				
				.generate(sc::next)
				.map(s -> s.toUpperCase())
				.filter(s-> s.startsWith("S"))
				.limit(3)
				.toList();			
		
		pepe = new ArrayList<String>(pepe);
		
		System.out.println("Pepe inicial: ");
		System.out.println(pepe);
		
		
		List<String> jorgito = new ArrayList<String>();

		Consumer<String> pAdd = pepe::add;
		
		Consumer<String> jAdd = jorgito::add;
		Consumer<String> jAddL = (s)->jorgito.add(s);
		
		jAdd.accept("Hola");
		
		PalabrasContainer cont = new PalabrasContainer();
		
		cont.getPalabraOpt()
			.ifPresent(jAdd);
		
		cont.getPalabraOpt()
			.ifPresent(pepe::add);
	
		
		System.out.println("Pepe");
		System.out.println(pepe);
		System.out.println("Jorgito");
		System.out.println(jorgito);
		
		 PrintStream salida = System.out;
		
		 jorgito.forEach(salida::println);
		 
		 pepe.forEach(System.out::println);
		 
		 
		 
		
	}

}
