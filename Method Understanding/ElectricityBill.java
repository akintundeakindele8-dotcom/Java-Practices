public class ElectricityBill{
	public static int unitPricing(int unit){
		if(unit > 300){
			return 90;
		}
		if(unit > 100){
			return 70;
		}
		else{
			return 50;
		}
	}
	public static int totalAmount(int unit, int price){
		return unit * unitPricing(unit) + 1500;
	}
	public static void printSummary(int unit, int price, int totalAmount){
	System.out.printf("The price for %d number of units is NGN%d%nThere is a NGN1500 fixed service charge%nThe total price per unit is %d%n", unit, price, totalAmount);
	}
	public static void main(String[] args){
		printSummary(0, unitPricing(0), totalAmount(0, unitPricing(0)));
		printSummary(100, unitPricing(100), totalAmount(100, unitPricing(100)));
		printSummary(101, unitPricing(101), totalAmount(101, unitPricing(101)));
		printSummary(300, unitPricing(300), totalAmount(300, unitPricing(300)));
		printSummary(301, unitPricing(301), totalAmount(301, unitPricing(301)));	
	}
}