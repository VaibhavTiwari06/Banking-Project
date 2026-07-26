package Temp;
public class BankApplicationTask1 {
	private String accountNum ;
	private double balance ;
	public BankApplicationTask1(String accountNum, double balance) {
		super();
		this.accountNum = accountNum;
		this.balance = balance;
	}
	public String getAccountNum() {
		return accountNum;
	}
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String withdraw(double ammount) throws IllegalArgumentException{
		if(ammount > this.balance) throw new IllegalArgumentException("Insufficient balance") ;
		else this.balance = this.balance - ammount ;
		return "Ammount Deducted Successfully";
	}
	

}
