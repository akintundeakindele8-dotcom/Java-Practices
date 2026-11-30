public class Multiple{
	public static boolean isMultiple(int value1, int value2){
		if(value2 % value1 == 0){
			return true;
		}
			return false;
	
	}
	public static void printSummary(int value1, int value2, boolean result){
	System.out.printf("The result for whether %d is a multiple of %d is %b%n", value2, value1, result);
	}
	public static void main(String[]args){
		printSummary(2, 4, isMultiple(2, 4));
		printSummary(5, 8, isMultiple(5, 8));
		printSummary(3, 9, isMultiple(3, 9));	
	}
}