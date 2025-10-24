import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Main2 {
	
	public static void main(String[] args) {
		
		BotellaAgua botellin = new BotellaAgua(2);
		
		Supplier<Double> bgp =  botellin::getPeso;
		
		Function<BotellaAgua, Double> gp = BotellaAgua::getPeso;
		
		 Supplier<BotellaAgua> ge = BotellaAgua::getRandom;
		
		
		 List<BotellaAgua > bo = Stream
				 .generate(BotellaAgua::getRandom)
			 	.limit(5)
			 	.toList();
		 
		 bo.stream()
		 	.map(BotellaAgua::getPeso)
		 	.forEach(System.out::println);
		 
		 
			 
	}

}
