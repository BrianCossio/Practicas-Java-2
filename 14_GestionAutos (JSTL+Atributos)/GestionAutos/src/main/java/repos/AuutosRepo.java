package repos;

import java.util.ArrayList;
import java.util.List;

import exceptions.AutoNoEncontradoException;
import models.Auto;

public class AuutosRepo {

	
	private static AuutosRepo singleton;
	
	public static AuutosRepo getInstance() {
		if(singleton == null)
			singleton = new AuutosRepo();
		return singleton;
		
	}
	
	
	private List<Auto> listaInterna;
	private int ultimaId;

	private AuutosRepo() {
		this.listaInterna = new ArrayList<Auto>();
	}
	
	public void agregar(Auto auto) {
		this.listaInterna.add(auto);
	}
	
	
	public List<Auto> getAll(){
		return  this.listaInterna.stream().toList();
	}
	
	public Auto buscar(String patente) throws AutoNoEncontradoException {
		Auto buscado = this.listaInterna.stream()
				.filter( a -> a.getPatente() == patente )
				.findAny()
				.orElseThrow(  ()-> new AutoNoEncontradoException(patente)    );
		
		return buscado;
				
	}
	
	
	
	
	
	
	
	
}
