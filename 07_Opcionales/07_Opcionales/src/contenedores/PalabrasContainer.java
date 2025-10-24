package contenedores;

import java.util.Optional;

public class PalabrasContainer {

	
	public String getPalabra() {
		double num = Math.random();
		if(num > 0.5) {
			return "Hola";
		}
		return null;
		
	}
	
	public Optional<String> getPalabraOpt(){
		double num = Math.random();
		if(num > 0.5) {
			return Optional.of("Hola");
		}
		return Optional.empty();
	}
}
