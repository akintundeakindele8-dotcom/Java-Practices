import java.util.Arrays;
public class ArrayChecker{
	public static boolean checkIn(int[]numbers, int value){
		boolean checker = false;
		for(int index = 0; index <= numbers.length-1; index++){
			if(value == numbers[index]){
				checker =true;
				break;
			}
				


		}
			return checker;
	
	
	
	}
	public static void main(String[] args){
		int[] number = {1, 2, 3, 4};
		System.out.print( checkIn( number, 5));
		
		
	}
}