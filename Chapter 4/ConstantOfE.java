import java.util.Scanner;
public class ConstantOfE{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter number to find factorial: ");
			int number = input.nextInt();
			int product = 1;
			double valueOfE = 1;
			int storeValueForFactorial = number;
		while(storeValueForFactorial -1  != 0){
			product *= storeValueForFactorial;
			System.out.println(product);
			storeValueForFactorial--;
			if(storeValueForFactorial -1 == 0){
				while(number-1 != 0){
					valueOfE = ((double)1 / product);
					System.out.println(valueOfE);
					number--;
				}
			}
		}
		//System.out.print(valueOfE);
		
	}	
}