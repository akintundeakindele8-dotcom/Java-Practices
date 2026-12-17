public class Tri{
	public static void main(){
		for(int row = 1; row <= 5; row++){
			for(int space = 5; space >= row; space--){
				System.out.print(" ");
			}
				for(int star = 1; star <= row; star++){
					int middleStar = 1;
					while(row >= 3){
						if((star / 0.5) % middleStar == 0){
							continue;
						}
						middleStar++;
					}
					System.out.print("* ");
				
				}
			
			System.out.println();
		}
	}
}
