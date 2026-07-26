package Temp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankApplicationTask1_Test {
   @Test
   void testWithdrawInsufficientFunds() {
	   BankApplicationTask1 account = new BankApplicationTask1("123", 100.0);
       Exception ex = assertThrows(IllegalArgumentException.class, () -> {
           account.withdraw(200.0);
       });
       assertEquals("Insufficient balance", ex.getMessage());
   }
}
