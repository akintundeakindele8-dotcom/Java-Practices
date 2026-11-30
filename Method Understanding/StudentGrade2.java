public class StudentGrade2{
	public static int score(int score){
		return score;
}
	public static String letterGrade(int theScore){
		String letter;
		if(score(theScore) > 90){
			letter = "A";
		}
		if(score(theScore) > 80){
			letter = "B";
		}
		if(score(theScore) > 70){
			letter = "C";
		}
		if(score(theScore) > 60){
			letter = "D";
		}
		else{
			letter = "F";
		}
			return letter;
	
	}
	public static String profile(String name){
		return name;
	}
	public static void main(String[] args){
		int score = score(43);
		String name = profile("Ak");
		String grade = letterGrade(score);
	System.out.printf("%s got a %d and a %s on had result", name, score, grade);

	}
}