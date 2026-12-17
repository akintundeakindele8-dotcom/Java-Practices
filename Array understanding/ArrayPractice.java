import java.util.Arrays;
public class ArrayPractice{
	public static void main(String[] args){
		int[] values = {3, 2, 5, 6, 1, 4, 7};
		//Arrays.sort(values);
		//Arrays.fill(values, 8);
		
		//int index = 0;
			//System.out.println(values[3]);
		int numberOfValues = values.length;
			System.out.println(numberOfValues);
		/*for(int index = 0; index < values.length; index++){
			System.out.print(values[index] + ",");
		} */
		for(int value:values){
			System.out.print(value + ",");
			
		}
		/*while(index < values.length){
			System.out.print(values[index] + ",");
			index++;
		}*/
		
	}

}