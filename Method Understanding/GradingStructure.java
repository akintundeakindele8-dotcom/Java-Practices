public class GradingStructure{
	public static String getGradeLetter(int score){
		if(score > 69){
			return "A";
		}
		if(score > 59){
			return "B";
		}
		if(score > 49){
			return "C";
		}
		else{
			return "F";
		}

	}
	public static void printingGrade(String grade, int score){
		System.out.printf("The student got %s which is an %d%n", grade, score);
	}
	public static void main(String[] args){
		printingGrade(getGradeLetter(70), 70);
		printingGrade(getGradeLetter(69), 69);
		printingGrade(getGradeLetter(60), 60);
		printingGrade(getGradeLetter(59), 59);
		printingGrade(getGradeLetter(50), 50);
		printingGrade(getGradeLetter(49), 49);

	
	}

}