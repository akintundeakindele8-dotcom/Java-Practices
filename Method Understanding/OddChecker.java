import java.util.Arrays;
public class OddChecker{
	public static int checkIn(int[]number){
		int[] position = new int[number.length / 2] ;
		int[] checker = [0];
		
		for(int index = 0; index >= number.length-1; index++){
			if(index % 2 != 0){
			position[checker] = number[index];
			}
		}
		return position;
	
	} 
	public static void main(String[] args){

		int[] value = {1,2,3,4,5};
	 	System.out.print(checkIn(value));
	
	}
}