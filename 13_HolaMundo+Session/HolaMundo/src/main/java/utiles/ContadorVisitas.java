package utiles;

public class ContadorVisitas {

	private int cantVisitas;

	public int getCantVisitas() {
		return cantVisitas;
	}
	
	public void incrementar() {
		this.cantVisitas++;
	}

	@Override
	public String toString() {
		return ""+this.cantVisitas;
	}
	
	
	
}
