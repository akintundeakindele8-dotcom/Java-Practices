import java.util.Scanner;
public class BmiCalculator{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter height in centimeters: ");
			double height = input.nextDouble();
		while(height < 91.44 || height > 271.78 ){
			System.out.print("Enter correct height in centimeters: ");
				height = input.nextDouble();
		}
		System.out.print("Enter weight in kg: ");
			double weight = input.nextDouble();
		while(weight < 24.947 || weight > 453.592 ){
			System.out.print("Enter correct weight in kg: ");
				weight  = input.nextDouble();
		}
		double bmi = (weight / Math.pow(height, 2)) * 703;
		if(bmi >= 30 ){
			System.out.print("You are Obese");
		}
		else if(bmi > 24.9  ){
			System.out.print("You are Overweight");
		}	
		else if(bmi > 18.4 ){
		System.out.print("You are Normal Weight");
		}	
		else if(bmi <= 18.4 ){
		System.out.print("You are Underweight");
		}
	}
}