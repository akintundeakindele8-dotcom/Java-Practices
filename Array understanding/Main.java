import java.util.Arrays;
import java.util.Scanner;
public class Main{
	public static void main(String[] args){
Scanner input = new Scanner(System.in);
		/*String[] fruits = {"Beery", "Grape", "Apple", "Orange"};
		fruits[3] = "pinapple";
		int numberOfFruits = fruits.length;
		
		System.out.println(fruits[2]);
		System.out.println( numberOfFruits);
		//for(int index = 0; index < fruits.length; index++){
		//	System.out.print(fruits[index ] + " ");
		//}
		//Arrays.sort(fruits);
		Arrays.fill(fruits, "Cucumber");
		//Enhanced for loop
		for(String fruit: fruits){ 
		//fruit is a unique identifier for each element in the //array			
			System.out.println(fruit);
		}*/
		int[] numbers;
		int storage;
		System.out.print("How many numbers do you want to print out: ");
			storage = input.nextInt();
		numbers = new int[storage];

		for(int index = 0; index < numbers.length; index++){
			System.out.print("Enter a number: ");
			numbers[index] = input.nextInt();
	
		}
		for(int values:numbers){
			System.out.println(values + " ");
		}

	}
}