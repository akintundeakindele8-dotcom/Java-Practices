import java.util.Scanner;
public class BinaryToDecimal{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);	
		System.out.print("Enter a binary number: ");
			int binaryNumber = input.nextInt();
		int counter = 0;
		int decimalNumber = 0;
		while(binaryNumber != 0){
			int singleDigit = binaryNumber % 10;
			System.out.println(singleDigit);
			decimalNumber = decimalNumber +  (int) (singleDigit * Math.pow(2, counter));
			
			binaryNumber = binaryNumber / 10;
			counter++;
		}
		System.out.print(decimalNumber);
	}	
}