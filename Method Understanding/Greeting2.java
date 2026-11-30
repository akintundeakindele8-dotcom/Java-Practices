public class Greeting2{
	public static String sayGoodMorning(String greeting){
		return greeting;
	}
	public static String yourName(String name){
		return name;
	}
	public static void printing(String name, String greeting){
		System.out.printf("Hello %s, %s", name, greeting);
	}
	public static void main(String[] args){
		printing(yourName("Ak"),  sayGoodMorning("Good Morning"));
	
	}

}