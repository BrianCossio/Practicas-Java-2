package utils;

public class Alternador<T> {

	private T primario;
	private T secundario;
	private boolean usarPrimario;

	public Alternador() {
		this.usarPrimario = true;
	}
	
	public T getActivo() {
		return usarPrimario ? 
				primario : secundario;
	}
	
	public void alternar() {
		this.usarPrimario = !this.usarPrimario;
	}
	
	
	

	public T getPrimario() {
		return primario;
	}

	public void setPrimario(T primario) {
		this.primario = primario;
	}

	public T getSecundario() {
		return secundario;
	}

	public void setSecundario(T secundario) {
		this.secundario = secundario;
	}

}
