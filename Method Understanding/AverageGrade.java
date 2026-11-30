public class AverageGrade{
	public static double score(int first, int second, int third){
		return (first + second + third)/ 3.0;
	}
	public static String letterGrade(double average){
		if(average >= 70){
			return "A";
		}
		if(average >= 60){
			return "B";
		}
		
		if(average >= 50){
			return "C";
		}
		
		else{
			return "F";
		}
		
	}
	public static void letterGrade(int first, int second, int third, String grade, double average){
		System.out.printf("The student got score of %d %d %d%nHis average is %.2f%nHe got a final grade of %s", first, second, third, average, grade);
		
	}
	public static void main(String[] args){
		int a = 70;
		int b = 90;
		int c = 80;
		double average = score(a, b, c);
		String grade = letterGrade(score(a, b, c));
		letterGrade(a, b, c, letterGrade(score(a, b, c)), score(a, b, c));
	}
}
			
	
	
	