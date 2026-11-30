public class ParkingTicket{
	public static String customerName(String name){
		return name;
	}
		
	public static double parkingCharge(int hour){
		if(hour == 24){
			return 10.00;	
		}
		if(hour > 3){
			return 2.00 + 0.5 * (hour - 3);	
		}
		else{
			return 2.00;	
		}

	}
	public static void printSummary(String name, int hour, double totalAmount){
		System.out.printf("%s had their car parked for %d hours%nThe total parking ticket is $%.2f%n", name, hour, totalAmount);
	}
	
	public static void main(String[] args){
		printSummary(customerName("steven"), 4, parkingCharge(4));
	}
}