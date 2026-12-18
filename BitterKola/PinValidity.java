import java.util.Scanner;
public class PinValidity{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a four digit pin: ");
			int pin = input.nextInt();
		while(pin < 1000 || pin > 9999 ){
			System.out.print("Invalid PIN\n");
			System.out.print("Enter a four digit pin: ");
				pin = input.nextInt();
			
		}
		if(pin > 999 || pin < 10000){
			System.out.print("Valid PIN");
		}
	}
}