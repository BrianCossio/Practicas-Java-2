
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Main2 {

	public static void main(String[] args) {

		Supplier<BotellaAgua> generadorin = 
				()-> BotellaAgua.getRandom();

		Predicate<BotellaAgua> prediVacia 
			= (b)->BotellaAgua.estaVacia(b);
			
		Predicate<BotellaAgua> prediVaciaR 
			= BotellaAgua::estaVacia;
		
		Stream.generate(generadorin)
		.limit(20);
		
		//.forEach(  (b)-> System.out.println(b) );
		
		//Forma final: //Usa los metodos estaticos creados en el modelo llamados con ::
		Stream.generate(BotellaAgua::getRandom)//crea botellas con valores random menores a 5
			.filter(BotellaAgua::estaVacia)//aplica un filtro, en este caso el metodo solo deja pasar cada botella creada en 0, vacia
			.limit(6)//limita la creacion de botellas a 6, sino seria infinito
			.forEach(System.out::println);//imprime todo lo creado
		

	}

}
