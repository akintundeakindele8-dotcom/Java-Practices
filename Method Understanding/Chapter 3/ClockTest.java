import java.util.Scanner;
public class ClockTest{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		Clock time1 = new Clock(12, 36, 45);
			
		System.out.printf("The time is currently %d:%d:%d", time1.setHour(), time1.setMinutes(), time1.setSeconds() );
	}
}