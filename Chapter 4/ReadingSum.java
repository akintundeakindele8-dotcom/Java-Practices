import java.util.Scanner;
public class ReadingSum{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
			int initialValue = input.nextInt();
			
		System.out.printf("Enter number to sum to get %d: ", initialValue);
			int numberToSum = input.nextInt();
		System.out.print("Enter another number: ");
			int number2ToSum = input.nextInt();
		int sum = numberToSum + number2ToSum;
		if(sum < initialValue){
			while(sum != initialValue){
				System.out.print("Enter another number: ");
					number2ToSum = input.nextInt();
				sum = sum + number2ToSum;
				if(sum == initialValue || sum > initialValue){
					System.out.print("Number reached");
				}
			}
		}
	}	
}