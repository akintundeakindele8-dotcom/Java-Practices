public class NumberSong2{
	public static void main(String[] args){
	for(int row = 1; row <= 8; row++){
		for(int numberRow = row; numberRow <= 8 ; numberRow++){
			System.out.print(numberRow);
			
		}
		
	System.out.println();
	}
	for(int row = 8; row >= 1; row--){
		for(int numberRow = row; numberRow <= 8 ; numberRow++){
			System.out.print(numberRow);
			
		}
		for(int numberRow = 8; numberRow >= row ; numberRow--){
			System.out.print(" ");
			
		}
		

		
	System.out.println();
	}
	



	}

}