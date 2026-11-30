public class DiscountOnProduct{
	public static double calculateDiscountedPrice(double price, double discountPercent){
		return price * discountPercent;	
	}
	public static double newPrice(double price, double discountedPrice){
		return price - discountedPrice;	
	}  
	public static void discountedPricePrinter(double price, double discount, double discountedPrice){
		System.out.printf("The original price: %.2f%nThe discount applied:%.2f%nThe new price:%.2f%n",price, discount, discountedPrice );
	}
	public static void main(String[] args){
		double price = 5000;
		double discount = 0.1;
		double discountedPrice = 5000 - (5000 * 0.1);
		discountedPricePrinter(price, discount, newPrice(price, calculateDiscountedPrice(price, discount)));
		discountedPricePrinter(2500, 0, newPrice(2500, calculateDiscountedPrice(2500, 0)));
		discountedPricePrinter(100, 1, newPrice(100, calculateDiscountedPrice(100, 1)));


	}
}