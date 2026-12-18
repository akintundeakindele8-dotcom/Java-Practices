import java.util.Scanner;
public class GasMileage{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int trip = 0;
		double total = 0.0;
		System.out.print("Enter number of miles driven or -1 to quit entering: ");
			int mile = input.nextInt();
		System.out.print("Enter number of gallons used or -1 to quit entering: ");
			int gallon = input.nextInt();
			
			
			
		while (mile != -1){
			double milePerGallon = mile / gallon;
			trip = trip + 1;
			System.out.printf("The truck usage was %.2f milespergallon in %d number of trips%n", milePerGallon, trip);
			System.out.print("Enter number of miles driven or -1 to quit entering: ");
				mile = input.nextInt();
				System.out.print("Enter number of gallons used or -1 to quit entering: ");
				gallon = input.nextInt();
				total = total + milePerGallon;
					
					
		}
			
		if (trip != 0){
			double average = total / trip;
			System.out.printf("The total number of Miles per Gallon is %.2f%n", total);
			System.out.printf("The average number of Miles per Gallon is %.2f%n", average);
				
		}
		else{
			System.out.print("No miles or gallons were entered");
		}	
	}
}