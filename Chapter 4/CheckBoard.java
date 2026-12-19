public class CheckBoard{
	public static void main(String[] args){
		for(int row = 1; row <= 10; row++){
			for(int star = 1; star <= 8; star++){
				if(row % 2 == 0 && star == 1){
					System.out.print(" ");	
				}
				System.out.print("* ");
			}
			System.out.println();
		}
	}	
}