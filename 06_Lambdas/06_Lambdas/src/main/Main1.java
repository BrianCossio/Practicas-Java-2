package main;

import java.util.function.Predicate;

import interfaces.Comunicador;
import interfaces.Pesable;

public class Main1 {
	public static void main(String[] args) {

		Pesable pesablilin = new Pesable() {

			@Override
			public double getPesoEnGr() {
				return 1874;
			}
		};
		Pesable pesi = ()-> 1453;

		System.out.println(pesablilin.getPesoEnKg());

		
		
		
		Predicate<Integer> esPar = new Predicate<Integer>() {

			
			
			@Override
			public boolean test(Integer i) {
				return i % 2 == 0;
			}
		};

		Predicate<Integer> esParLamda = (Integer i) -> {
			return i % 2 == 0;
		};

		Predicate<Integer> esParLambaLinda = (Integer i) -> i % 2 == 0;

		Predicate<Integer> esParPerfecta = i -> i % 2 == 0;

		esParPerfecta.negate();
		
		Comunicador comu = new Comunicador() {
			
			@Override
			public String recibir() {
				return "Hola";
			}
			
			@Override
			public void enviar(String msj) {
		            System.out.println(msj);
			}
		};
		
		comu.enviar("Que ondaaaa?");
		
		//Comunicador comu2 = ()->"hola";
		
	}
}
