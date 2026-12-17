import java.security.SecureRandom;
import java.util.Arrays;
public class RollDie{
	public static void main(String[] args){
		SecureRandom randomNumber = new SecureRandom();
		int[] frequency = new int[7];
		for(int roll = 0; roll <20; roll++){
			frequency[1 + randomNumber.nextInt(6)]++;		
		}
		for(int face = 1; face < frequency.length; face++){
			System.out.printf("%d %5d%n", face, frequency[face]);
		}
	}
}
