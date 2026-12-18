import java.util.Scanner;
public class SurveyResponse{
	public static void main(){
		Scanner input = new Scanner(System.in);
		int[] responses = new int [20];
		int[] frequency = new int[6];
		for(int indexResponses = 0; indexResponses < responses.length; indexResponses++){
			System.out.print("Enter a response: ");
			responses[indexResponses] = input.nextInt();
		}
		for(int indexResponses = 0; indexResponses < responses.length; indexResponses++){
			try{
				++frequency[responses[indexResponses]];
			}
			catch(ArrayIndexOutOfBoundsException e){
				System.out.println(e);
				System.out.printf("response[%d] = %d%n", index90Responses, responses[indexResponses]);			
			}
		}
		for(int rating = 1; rating < frequency.length; rating++){
			System.out.printf("%d	%d%n", rating, frequency[rating]);
		
		}
	}	
	
}
