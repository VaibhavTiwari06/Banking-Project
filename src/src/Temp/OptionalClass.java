package Temp;
import java.util.Optional;
public class OptionalClass {
	static String findUser(boolean e) {
		 return e ? "Alice": "" ;
	}
	public static void main(String[] args) {	 
		 String name  = findUser(false);
		 if(name.isEmpty()) System.out.println("User: " + name);
		 else System.out.println("Upper: " + name.toUpperCase());
	}

}


