package utils;

public class AlternadorMagico {

	private Object primario;
	private Object secundario;
	private boolean usarPrimario;

	public AlternadorMagico() {
		this.usarPrimario = true;
	}
	
	public Object getActivo() {
		return usarPrimario ? 
				primario : secundario;
	}
	
	public void alternar() {
		this.usarPrimario = !this.usarPrimario;
	}
	
	
	

	public Object getPrimario() {
		return primario;
	}

	public void setPrimario(Object primario) {
		this.primario = primario;
	}

	public Object getSecundario() {
		return secundario;
	}

	public void setSecundario(Object secundario) {
		this.secundario = secundario;
	}

}
