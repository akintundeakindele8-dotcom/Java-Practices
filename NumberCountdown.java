public class NumberCountdown{
	public static void main(String[] args){
	for(int number = 10; number >= 1; number--){
	System.out.printf("%d", number);
	if(number == 1){
	System.out.printf("/nBlastoff");
	}
	}
	}
}