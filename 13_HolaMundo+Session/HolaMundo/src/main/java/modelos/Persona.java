package modelos;

public class Persona {

	private double altura;
	private int edad;
	private double peso;

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public Persona(double altura, int edad, double peso) {
		super();
		this.altura = altura;
		this.edad = edad;
		this.peso = peso;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	@Override
	public String toString() {
		return "Persona [altura=" + altura + ", edad=" + edad + ", peso=" + peso + "]";
	}

}
