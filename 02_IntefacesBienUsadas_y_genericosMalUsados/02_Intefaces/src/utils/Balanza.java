package utils;

import intefaces.Pesable;

public class Balanza {

	
	public Pesable getMasPesado
		(Pesable pesable1, Pesable pesable2) {
	    double peso1 = pesable1.getPesoEnGr();
	    double peso2 = pesable2.getPesoEnGr();
		
//		return peso1 >= peso2 ? pesable1 : pesable2; 
		
	    if(peso1 >= peso2) {
	    	return pesable1;
	    }else {
	    	return pesable2;
	    }
	}
}
