import java.util.Arrays;
public class CountingScores{
	public static int countPassingScores(int[]scores){
		int counter = 0;
		for(int index = 0; index < scores.length; index++){
			if(scores[index] > 49){
				counter++;
			}
		}
		return counter;
		
	}
	public static void toPrint(int[]scores, int result){
		System.out.printf("Scores: %s%n", Arrays.toString(scores));
		System.out.printf("Number of score from 50 and above is %d%n", result);	
	}
	public static void main(String[] args){
		int[] scores = {70, 55, 90, 48, 62};
		int[] scores2 = {10, 20, 30};

		toPrint(scores, countPassingScores(scores));
		toPrint(scores2, countPassingScores(scores2));	
	}	
}