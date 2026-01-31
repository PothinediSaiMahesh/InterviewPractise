package in.nit.sai;

import java.util.Optional;

public class OptionalClass {

	public static void main(String[] args) {
		
		
		Optional<String> name = Optional.of("Alice");
		
		System.out.println(name.isPresent());
		System.out.println(name.get());
		System.out.println(name.orElse("Default"));
		
		Optional<String> empty = Optional.empty();
		System.out.println(empty.orElse("Defualt"));

	}

}
