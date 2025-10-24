package models;

public class Auto {
	private long id;
	private String patente;

	private double velocidad;

	public Auto(String patente, double velocidad) {

		this.patente = patente;
		this.velocidad = velocidad;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getPatente() {
		return patente;
	}

	public void setPatente(String patente) {
		this.patente = patente;
	}

	public double getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(double velocidad) {
		this.velocidad = velocidad;
	}

}
