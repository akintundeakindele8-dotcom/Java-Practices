public class GradingSystem{
	public static boolean isPassing(int grade){
		if(grade > 50){
			return true;
		}
		else{
			return false;
		}
	}
	public static int largerof(int a, int b){
		int largest =  a;
		if(b > largest){
			return b;
		}
		else{
			return a;
		}
	}
	public static void printingResult(int grade, boolean result){
		System.out.printf("The grade %d is %b%n", grade, result);
		
	}
	public static void printingLargest(int number){
		System.out.printf("The largest number is %d", number);
	}

	public static void main(String[] args){
		printingResult(50, isPassing(50));
		printingLargest(Largerof(43, 45));
	
	
	}
	
}