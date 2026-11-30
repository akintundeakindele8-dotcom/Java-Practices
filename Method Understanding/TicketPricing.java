public class TicketPricing{
	public static int getTicketPrice(int age){
		if(age >= 60){
			return 1000;
		}
		else if(age >= 18){
			return 2500;
		}
		else if(age >= 5){
			return 1000;
		}
		else{
			return 0;
		}
	}
	public static int costOfTicket(int amount, int age){
		return amount * getTicketPrice(age);	
	}
	public static void printSummary(int age, int price, int amount, int totalPrice){
		System.out.printf("The age of the customer is %d%nThe price of one ticket is NGN %d%nThe amount of tickets bought are %d%nThe total price of tickets is NGN %d%n", age, price, amount, totalPrice);
	}

	public static void main(String[] args){
		printSummary(4, getTicketPrice(4), 16, costOfTicket(10, 4));
		printSummary(5, getTicketPrice(5), 7, costOfTicket(7, 5));
		printSummary(17, getTicketPrice(17), 8, costOfTicket(8, 17));
		printSummary(18, getTicketPrice(18), 9, costOfTicket(9, 18));
		printSummary(59, getTicketPrice(59), 11, costOfTicket(11, 59));
		printSummary(60, getTicketPrice(60), 12, costOfTicket(12, 60));


	}
}