public class ArrayAverage{
	public static int calclateAverage(int[]scores){
		int sum = 0;
		for(int index = 0; index < scores.length; index++){
			sum += scores[index];	
		}
		int average = sum / scores.length;		
		return average;
	}
	public static void main(String[] args){
		int[]scores = {70, 55, 90, 48, 62};
		int[] scores2 = {100, 100, 100};
		System.out.println(calclateAverage(scores));
		System.out.println(calclateAverage(scores2));

		
	}		
	
}
	