import java.util.Scanner;
public class PetrolPurchaseTest{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		PetrolPurchase station1 = new PetrolPurchase("Toyota", "Diesel", 100.00, 0.15);
		PetrolPurchase station2 = new PetrolPurchase("Oando", "Petrol");
	
		System.out.printf("At %s the price of one liter of %s  %.2f with a discount of %.2f", station1.getName(), station1.getType(), station1.getPrice(), station1.getDiscount());
		System.out.print("\nWhat how many liters of diesel do you want: ");
			int amount = input.nextInt();
		station1.setPurchaseAmount(amount);
		System.out.printf("Your total amount of diesel is %.2f", station1.getPurchaseAmount());
	}

}