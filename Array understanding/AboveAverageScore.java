import java.util.Arrays;
public class AboveAverageScore{
	public static double averageScore(int[] score){
		int sum = 0;
		for(int index = 0; index < score.length; index++){
			sum += score[index];			
		}			
		int average = sum / score.length;
		return average;
	}
	public static int countAboveAverage(int[] score, double average){
		int count = 0;
		for(int index = 0; index < score.length; index++){
			if(score[index] > average){
				count++;	
			}
		}
		return count;	
	}
	public static void toPrint(int[]score, double average, int count){
		System.out.printf("The scores: %s%n", Arrays.toString(score));
		System.out.printf("The average of the scores is %f%n", average);
		System.out.printf("The number of scores above the average is %d%n", count);
	}
	public static void main(String[] args){
		int[] score = {70, 55, 90, 48, 62};
		int[] score2 = {50, 50, 50};
		int[] score3 = {1, 2, 100};
		toPrint(score, averageScore(score), countAboveAverage(score, averageScore(score)));
		toPrint(score2, averageScore(score2), countAboveAverage(score2, averageScore(score2)));
		toPrint(score3, averageScore(score3), countAboveAverage(score3, averageScore(score3)));
	}
	
}
