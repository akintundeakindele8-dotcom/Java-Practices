public class TaxAmount{
	public static void main(String[] args){
		double total = 	calculation(23.0, 4);
		recieptPrinter(total);
		

	}
	public static double calculation(double price, int quantity){
		return price * quantity;
	}

	public static void recieptPrinter(double total){
	System.out.printf("The  total amount for is: %f", total);
	}
}