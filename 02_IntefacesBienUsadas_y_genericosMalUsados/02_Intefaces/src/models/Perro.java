package models;

import intefaces.Pesable;

public class Perro implements Pesable{

	private String nombre;
	private double pesoEnKg;
	
	
	
	public Perro(String nombre, double pesoEnKg) {
		super();
		this.nombre = nombre;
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



	@Override
	public double getPesoEnGr() {
		return this.pesoEnKg *1000;
	}
	
	

	
}
