package Temp;
import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class JUnitTask {
	   @Test
	   void testAddition() {
	       Demo01_Calculator calc = new Demo01_Calculator();
	       assertEquals(15, calc.add(10, 5));
	   }
	   @Test
	   void testAdditionFail() {
	       Demo01_Calculator calc = new Demo01_Calculator();
	       //fails
	       assertEquals(20, calc.add(10, 5), "Expected 20 but actual is 15");
	   }
}


