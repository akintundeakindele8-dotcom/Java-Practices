public class ChangeCalculator{
	public static double changeRecieved(double amount, double price){
		return amount - price;
	}
	public static String payer(String name){
		return name;
	}
	public static void receiptPrinting(double total, String name){
		System.out.printf("%s received %.2f in change for the goods he bought", name, total);
	}
	public static void main(String[] args){
		
		double total = changeRecieved(25.0, 22.4);
		receiptPrinting(total, payer("Ak"));	
	}
}