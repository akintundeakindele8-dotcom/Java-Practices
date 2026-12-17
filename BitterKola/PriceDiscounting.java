import java.util.Scanner;
public class PriceDiscounting{
	public static double toDiscount(){
		return 0.15;
	}	
	public static double toDiscountPrice(double price, double discount){
		double discountedAmount = price * discount;
		return discountedAmount;
	}
	public static double toGetFinalPrice(double price, double discountedAmount){
		double finalPrice = price - discountedAmount;
		return finalPrice;
	}
	public static void toPrintRecipt(double price, double discount, double discountedAmount, double finalPrice){
		System.out.printf("The original price is %.2f%nThe discount amount %.2f%nThe discounted Amount %.2f%nThe new price is %.2f%n", price, discount, discountedAmount, finalPrice);	
	}
	public static void main(String[] bumbum){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter price: ");
			double price = input.nextInt();
		double discount = toDiscount();
		double discountPrice = toDiscountPrice(price, discount);
		double finalPrice = toGetFinalPrice(price, discountPrice);
		toPrintRecipt(price, discount, discountPrice, finalPrice);
	}
}