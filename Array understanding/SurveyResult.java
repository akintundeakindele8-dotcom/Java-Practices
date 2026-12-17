import java.util.Scanner;
import java.util.Arrays;
public class SurveyResult{
	public static void main(String[] args){
			Scanner input = new Scanner(System.in);
			int[] surveyFrequency = new int[6];
			for(int index = 1; index < surveyFrequency.length; index++){
				System.out.printf("Enter the amount for rating of %d: ", surveyFrequency[index]+1);
				surveyFrequency[index] = input.nextInt();
			}
			System.out.print("Rating	Frquency\n");
			for(int rating = 1; rating < surveyFrequency.length; rating++){
				System.out.printf("%d %8d%n", rating, surveyFrequency[rating]);
			}									
			System.out.print(Arrays.toString(surveyFrequency));
	}	
}