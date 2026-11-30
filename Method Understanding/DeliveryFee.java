public class DeliveryFee{
	public static double getDeliveryFee(double orderTotal){
		if(orderTotal > 9999.99){
			return orderTotal;
		}
		else if(orderTotal > 4999.99){
			return orderTotal + 1500;
		}
		else{
			return orderTotal + 2500;
		}

	}

	public static void totalAmount(double totalAmount){
		System.out.printf("The total amount to pay is $%.2f%n", totalAmount);
	}
	public static void summaryAccount(double orderAmount, double totalAmount){
		System.out.printf("The total amount of goods brought $%.2f and the total ordering amount is $%.2f%n",orderAmount, totalAmount);
	}
	public static void main(String[] args){
		getDeliveryFee(12000);
		totalAmount(getDeliveryFee(12000));
		summaryAccount(12000, getDeliveryFee(12000));
		getDeliveryFee(10000);
		totalAmount(getDeliveryFee(10000));
		summaryAccount(10000, getDeliveryFee(10000));
		getDeliveryFee(9999);
		totalAmount(getDeliveryFee(9999));
		summaryAccount(9999, getDeliveryFee(9999));
		getDeliveryFee(5000);
		totalAmount(getDeliveryFee(5000));
		summaryAccount(5000, getDeliveryFee(5000));
		getDeliveryFee(4999);
		totalAmount(getDeliveryFee(4999));
		summaryAccount(4999, getDeliveryFee(4999));
	}
}

