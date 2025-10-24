package models;



public class Perro implements Comparable<Perro>{

	private String nombre;
	private String apellido;
	private double pesoEnKg;
	
	
	
	

	

	public Perro(String nombre, String apellido, double pesoEnKg) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.pesoEnKg = pesoEnKg;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public double getPesoEnKg() {
		return pesoEnKg;
	}



	public void setPesoEnKg(double pesoEnKg) {
		this.pesoEnKg = pesoEnKg;
	}



	public String getApellido() {
		return apellido;
	}



	public void setApellido(String apellido) {
		this.apellido = apellido;
	}



	public double getPesoEnGr() {
		return this.pesoEnKg *1000;
	}




	


	@Override
	public String toString() {
		return "Perro [apellido=" + apellido + ", nombre=" + nombre + ", pesoEnKg=" + pesoEnKg + "]";
	}



	@Override
	public int compareTo(Perro otro) {

		int resultado = 0;
		if(this.getPesoEnGr() > otro.getPesoEnGr()) {
			resultado = 1;
		}else  if(this.getPesoEnGr() < otro.getPesoEnGr()) {
			resultado = -1;
		}
		
		return resultado;
	}
	
	

	
}
