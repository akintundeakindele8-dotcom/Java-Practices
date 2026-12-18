import java.util.Scanner;
public class AccountTest2{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		Account account1 = new Account("Ak", "Blue", -88.00);
		
		account1.displayAccount(account1.name, account1.colour, account1.balance);
		System.out.print("Enter amount to deposit: ");
			double deposit = input.nextDouble();
		account1.toDeposit(deposit);
		account1.displayAccount(account1.name, account1.colour, account1.balance);

		System.out.print("Enter amount to Withdraw: ");
			double withdrawnAmount = input.nextDouble();
		if(account1.getBalance() < withdrawnAmount){
			System.out.print("Insufficient Balance");
		}
		else{
			account1.toWithdraw(withdrawnAmount);
			account1.displayAccount(account1.name, account1.colour, account1.balance);

		}

	}
}