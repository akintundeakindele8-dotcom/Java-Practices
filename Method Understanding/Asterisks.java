public class Asterisks{
	public static String asterisks(int rowCounter){
		for(int row = 1; row <= rowCounter; row++){
			for(int star = 1; star < rowCounter; star++){
				System.out.print("*");
			}
		System.out.println();
		}
	return "*";
	}
	
	public static void main(String[] args){
		asterisks(6);
	
	}	
	
}