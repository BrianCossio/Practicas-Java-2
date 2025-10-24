package exceptions;

public class AutoNoEncontradoException extends Exception {
	
	private String patente;

	public AutoNoEncontradoException(String patente) {

		super("No existe la patente "+patente);
		this.patente = patente;
	}

	
	
	
	

}
