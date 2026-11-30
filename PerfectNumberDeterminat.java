public class PerfectNumberDeterminant{
	public static int perfectNumber(int number){
	let sum = 0;
	for(int factor = 1; factor < number; factor++){
	if (number % factor == 0){
	sum += factor;
	}
	}
	if(sum == number){
		return sum;
	}
	else{
	return number;
	}
	}
	public static void main(String... args){

	System.out.printf("The %d is a perfect number", perfectNumber(6));

	}
		
}