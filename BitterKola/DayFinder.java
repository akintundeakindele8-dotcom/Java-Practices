import java.util.Scanner;
public class DayFinder{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter number of days from today: ");
			int numberOfDays = input.nextInt();
		int today = 0;
		int nextDay = (numberOfDays + today) % 7;
		switch (nextDay){
			case 0:
				System.out.print("It is Monday");
				break;
			case 1:
				System.out.print("It is Tuesday");
				break;
			case 2:
				System.out.print("It is Wednesday");
				break;
			case 3:
				System.out.print("It is Thursday");
				break;
			case 4:
				System.out.print("It is Friday");
				break;
			case 5:
				System.out.print("It is Saturday");
				break;
			case 6:
				System.out.print("It is Sunday");
				break;
		
		}
	}	
}