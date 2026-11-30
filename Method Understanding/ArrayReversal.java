import java.util.Arrays;
public class ArrayReversal{

	public static String [] reverseArray(String[]names){
		String [] reverse =new String[names.length];
		int reverseindex = 0;
		for(int index = names.length-1; index > -1; index--){
			reverse[reverseindex] = names[index];
			reverseindex++;	
			
		}
			return reverse;
	}



	public static void main(String[] args){
	
		String[] fruits = {"apple","berry","banana"};
	
			
		System.out.print(Arrays.toString(reverseArray(fruits)));
			
	}
}















/*or

import java.util.Arrays;
public class ArrayReversal{
	public static String reverseArray(String[]name){
		String[]reverse = new String[String[]name.lenght];
		
		for(index = name.lenght; index < -1; index--){
			reverse[name.lenght-1 - index] = name[index];
			
		}

		public static void main(String[] args){
		System.out.print(reverseArray(String[]name));
		}
}
*/