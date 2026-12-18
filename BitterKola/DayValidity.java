import java.util.Scanner;
public class DayValidity{
	public static void main(){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a day: ");
			int day = input.nextInt();
		System.out.print("Enter a month: ");
			int month = input.nextInt();
		System.out.print("Enter a year: ");
			int year = input.nextInt();
		if(day > 31 && month > 12 || year < 1000 ){
			System.out.print("Invalid date");
	}
	else{
			System.out.print("Valid date");
		}
	}

}