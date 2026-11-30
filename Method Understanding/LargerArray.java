import java.util.Arrays;
public class LargerArray{
	public static int ofLargestArray(int[]number){
		int[]numbers = new int[5];
		int maxValue = 0;
		for(int index = 0; index < 5; index++){			
				if(number[index] > maxValue){
					maxValue = number[index];
					
			 	}
			
		}
			
		return maxValue;

	}

	public static void main(String[] args){
		int [] numbers1 = {16, 15, 14, 17, 18};
		System.out.print(ofLargestArray(numbers1));
	
	}
}