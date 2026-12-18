public class NthTable{
	public static void main (String[] args){
	System.out.println("N	N^2	N^3	N^4");
		int n = 1;
	
		
		while(n <= 5){
		
		int n2 = n * n;
		int n3 = n2 * n;
		int n4 = n3 *n;
		System.out.printf("%d	%d	%d	%d%n", n, n2, n3, n4);
			n++;
				
		
		}
	}

}