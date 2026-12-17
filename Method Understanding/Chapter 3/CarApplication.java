import java.util.Scanner;
public class CarApplication{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		Car myCar1 = new Car("Lexus", 2025, 20_000_000);
		Car myCar2 = new Car("Toyota", 2016, 2_000_000);

		System.out.printf("Customer 1 have a %s from the year %d and it cost %.2f", myCar1.setModel(), myCar1.setYear(), myCar1.setPrice());
		System.out.printf("%nCustomer 2 have a %s from the year %d and it cost %.2f", myCar2.setModel(), myCar2.setYear(), myCar2.setPrice());
		double discount1 = 0.05;
		myCar1.getNewPrice(discount1);
		double discount2 = 0.07;
		myCar2.getNewPrice(discount2);
		System.out.printf("%nThe new price after a %.2f discount on the %s is %.2f", discount1, myCar1.setModel(), myCar1.setNewPrice());
		System.out.printf("%nThe new price after a %.2f discount on the %s is %.2f", discount2, myCar2.setModel(), myCar2.setNewPrice());

	}
	
}