public class HypotenusCalc{
	public static double measueSide(double value1, double value2){
		return Math.pow(value1, 2) + Math.pow (value2, 2);
	}
	public static double hypotenusComputaion(double value1, double value2){
		return Math.sqrt(measueSide(value1, value2));
	}
	public static void printSummary(double value1, double value2, double totalValue, double rootValue){
		System.out.printf("The side of the triangles are %.2f and %.2f%nThe total value is %.2f%nThe value of the %.2f%n", value1, value2, totalValue, rootValue);
	}
	public static void main(String[] args){
		printSummary(3, 4, measueSide(3, 4), hypotenusComputaion(3, 4));
		printSummary(5, 12, measueSide(5, 12), hypotenusComputaion(5, 12));
		printSummary(8, 15, measueSide(8, 15), hypotenusComputaion(8, 15));

	}
}