public class ProvenEven{
	public static Boolean isEven(int number){
		if(number % 2 == 0){
			return true;
		}
		else{
			return false;
		}
		}
	public static void printing(Boolean name){
		System.out.printf("%s", name);	
	}
	
	public static void main(String[] args){
		 
		 printing(isEven(12));
	}

}