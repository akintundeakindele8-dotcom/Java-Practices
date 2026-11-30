public class TempuratureConverter{
	public static double celsiusToFahrenheit(double celsius){
		double fahrenheit = (celsius * 9.0 ) / 5.0 + 32.0;
		return fahrenheit;
	}
	public static void tempPrinter(double farenheit){
		System.out.printf("The tempurature is %.2f F", farenheit);
	}
	public static void main(String[] args){
		double celcius = 0.0;
		
		celsiusToFahrenheit(celcius);
		tempPrinter(celsiusToFahrenheit(celcius));
	}
}