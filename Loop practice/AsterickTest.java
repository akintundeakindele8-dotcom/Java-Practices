public class AsterickTest{
	public static void main(String[] args){
	for(int row = 1; row <= 8; row++){
		for(int numberRow = 1; numberRow <= row ; numberRow++){
			System.out.print(" ");
		}
		for(int numberRow = 8; numberRow >= row ; numberRow--){
			System.out.print("* ");
		}
				
		
	System.out.println();
	}

}
}