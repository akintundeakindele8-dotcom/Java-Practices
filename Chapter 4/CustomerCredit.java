public class CustomerCredit{
	public static void main(String[] args){
	
		int accountNumber = 1234567890;
		int beginningBalance = 1000;
		int itemCharged = 250;
		int creditApplied = 200;
		int creditLimit = 1000;
		int newBalance = beginningBalance + itemCharged - creditApplied;
		System.out.printf("The new balance for customer account number %d is %d%n", accountNumber, newBalance);
		if(creditLimit > newBalance){
			System.out.print("You have not exceeded your limit");
		}
		else{
		System.out.print("Credit limit exceeded");
		}
	}
}	