import java.util.Optional;
import java.util.function.Consumer;

import contenedores.PalabrasContainer;

public class Main {

	public static void main(String[] args) {

		PalabrasContainer cont = new PalabrasContainer();
		
		
		
		String palabra = cont.getPalabra();
		Optional<String> optPa 
			= Optional.ofNullable(palabra);
		
		String pal = optPa
				.map( s -> s.toUpperCase() )
				.orElse(null);
		
		
		System.out.println(pal);

		
		
		////////////////////////////////
		
		String miPalabra = cont.getPalabraOpt()
				.map( s-> s.toUpperCase() )
				.orElse("");
		
		System.out.println(miPalabra);
		
		Consumer<String> mostrar 
			= (s)-> System.out.println(s);
		
		Runnable noEx = 
				()-> System.out.println("No existe");
		
		 cont.getPalabraOpt()
				.ifPresentOrElse(mostrar, noEx);
		
	}

}
