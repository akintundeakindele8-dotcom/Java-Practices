import java.util.Scanner;
public class Clock{
	public static int getTime(int hours, int minute){
		while(minute > 59){
			minute = minute - 60;
			hours++;		
		}
		return hours + minute;
	}
	public static void toPrint(int time){
		System.out.printf("The total time is %d", time);
	}
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.printf("Enter minutes: ");
				int minute = input.nextInt();
		System.out.printf("Enter hours: ");
				int hours = input.nextInt();


		while(hours > 24){
			System.out.printf("Enter hours: ");
				int hours = input.nextInt();
		}
		int totalTime = getTime(hours, minute);
		toPrint(totalTime);
	}	
}