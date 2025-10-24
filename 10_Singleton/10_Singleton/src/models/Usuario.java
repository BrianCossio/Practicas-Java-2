package models;

public class Usuario {
	
	
	//Estaticos
	
	private static Usuario unico;
	
	public static Usuario getInstance() {
		if(unico == null) {
			unico= new Usuario();			
		}
		return unico;
	}
	
	public static void crearUsuario() {
		
		if( unico == null ) {
			unico= new Usuario();
			
		}
	}
	//Fin estaticos
	
	private String nombre;
	private int puntos;
	
	
	private Usuario() {
		
	}
	
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getPuntos() {
		return puntos;
	}
	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}
	
	public void addPuntos(int delta) {
		this.puntos += delta;
	}
	
	

}
