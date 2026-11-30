public class Diamond{
	public static void main(String[] args){
	int length = 5;
	int row = 9;
	for(int line = 0; line <= row-1; line++){
		int distanceFromTop = line < 5 ? line : row - 1 - line;
		int space = length - 1 - distanceFromTop;
		int star = 2 * distanceFromTop  + 1;
		System.out.println(" ".repeat(space) + "*".repeat(star));
	} 
		
	

	}
}