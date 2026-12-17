public class Account{
	private String name;
	private String colour;
	private double balance;
	public Account(String name, String colour, double balance){
		this.name = name;
		this.colour = colour;
		if(balance > 0.0){
			this.balance = balance;
		}
	}
	public void setName(){
		this.name = name;
	}
	public String getName(){
		return name;
	}
	public void setColour(){
		this.colour = colour;
	}

	public String getColour(){
		return colour;
	}
	public double getBalance(){
		return balance;
	}
	
	public void toDeposit(double depositAmount){
		if(depositAmount > 0.0){
			balance = balance + depositAmount;
		}
	
	}
	public void toWithdraw(double withdrawnAmount){
		if(balance > withdrawnAmount){
			balance = balance - withdrawnAmount;
		}	
	}
	public static void displayAccount(Account()){
	System.out.print("The Account holder is %s%nThe colour of the account is %s%nThe Current balance is %.2f%n ", Account.getName, Account.getColour, Account.getBalance);	
	}
}