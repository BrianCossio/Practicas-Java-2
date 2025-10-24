
public class BotellaAgua {

	
	public static double getLitrosDuplicados(BotellaAgua b) {
		return b.getPeso() * 2;
	}
	
	public static BotellaAgua getRandom() {
		double aleatorio = (Math.random() * 5);
		return new BotellaAgua((int)aleatorio);
	}

	//()->BotellaAgua Supplier
	public static BotellaAgua getVacia() {
		return new BotellaAgua(0);
	}

	//(BotellaAgua,BotellaAgua)-> int
	public static int compararPorLitros(BotellaAgua b1, BotellaAgua b2) {
		return Double.compare(b1.litros, b2.litros);
	}

	public static boolean estaVacia(BotellaAgua b) {
		return b.litros == 0;
	}

	private double litros;

	public BotellaAgua(double litros) {
		super();
		this.litros = litros;
	}

	public double getLitros() {
		return this.litros;
	}

	public double getPeso() {
		return litros + 0.1;
	}

	public void setLitros(double litros) {
		this.litros = litros;
	}

	@Override
	public String toString() {
		return "BotellaAgua [litros=" + litros + "]";
	}

}
