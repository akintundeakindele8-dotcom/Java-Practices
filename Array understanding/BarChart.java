import java.util.Arrays;
public class BarChart{
	public static int[] toSetIndex(int[] score, int[]scoreCounter){
		for(int index = 0; index < score.length; index++){
			if(score[index] > 99){
				scoreCounter[10] += 1;
			}
			else if(score[index] > 90){
				scoreCounter[9] += 1;
			}
			else if(score[index] > 80){
				scoreCounter[8] += 1;
			}
			else if(score[index] > 70){
				scoreCounter[7] += 1;
			}
			else if(score[index] > 60){
				scoreCounter[6] += 1;
			}
			else if(score[index] > 50){
				scoreCounter[5] += 1;
			}
			else if(score[index] > 40){
				scoreCounter[4] += 1;
			}
			else if(score[index] > 30){
				scoreCounter[3] += 1;
			}
			else if(score[index] > 20){
				scoreCounter[2] += 1;
			}
			else if(score[index] > 10){
				scoreCounter[1] += 1;
			}
			else if(score[index] > 1){
				scoreCounter[0] += 1;
			}
		}		
		return scoreCounter;
		
	}
	public static void printStar(int[]scoreCounter){
		for(int index = 0; index < scoreCounter.length; index++){
			if (index == 10){
				System.out.printf("%5d: ", 100);
			}
			else{
				System.out.printf("%02d-%02d: ", index*10, index*10+9);
			}
			for(int star = 0; star < scoreCounter[index] ; star++){
				System.out.print("*");
			
			}
			System.out.println();		
		}
	
	}
	public static void main(String[] args){
		int[] score = {87, 68, 94, 100, 83, 78, 85, 91, 76, 87};
		int[] scoreCounter = new int[11];		
		printStar(toSetIndex(score, scoreCounter));
	}
	
	
}