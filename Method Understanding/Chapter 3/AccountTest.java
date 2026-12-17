import java.util.Scanner;
public class AccountTest{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		Account account1 = new Account("Ak", "Blue", -88.00);
		System.out.printf("Initial name for account1: %s%nColour of the account: %s%nBalance is: %.2f%n", account1.getName(), account1.getColour(), account1.getBalance());
		
		System.out.print("Enter amount to deposit: ");
			double deposit = input.nextDouble();
		account1.toDeposit(deposit);
		System.out.printf("New balance for %s is: %.2f%n", account1.getName(), account1.getBalance());
		System.out.print("Enter amount to Withdraw: ");
			double withdrawnAmount = input.nextDouble();
		if(account1.getBalance() < withdrawnAmount){
			System.out.print("Insufficient Balance");
		}
		else{
			account1.toWithdraw(withdrawnAmount);
			System.out.printf("New balance for %s is: %.2f%n", account1.getName(), account1.getBalance());
		}

	}
}