import java.util.Arrays;
public class ReverseArrays{
	public static int [] reverseArray(int[]numbers){
		int[]reverse = new int[numbers.length];
		int reverseindex = 0;
		for(int index = numbers.length-1; index > -1; index--){
			reverse[(numbers.length-1) - index] = numbers[index];
		}
			return reverse;
	}
		
	public static void main(String[] args){
		int [] numberArray = {5, 6, 7, 8};
		System.out.print(Arrays.toString(reverseArray(numberArray)));

	}

}