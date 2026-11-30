public class NumberGalour {
	public static void main(String[] args){
		for(int row = 1; row <= 8; row++){
			for(int numberInRow = row; numberInRow <= 8; numberInRow++){
				System.out.print(numberInRow);
			}
			System.out.println();
		}
		for(int row = 8; row >= 1; row--){
			for(int numberInRow = 8; numberInRow >= row; numberInRow--){
				System.out.print(numberInRow);
			}
					System.out.println();
		}		
	}




}
