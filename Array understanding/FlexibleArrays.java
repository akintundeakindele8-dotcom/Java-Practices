import java.util.ArrayList;
public class FlexibleArrays{
	public static void main(){
		//dynamic array
		ArrayList<Integer> number = new ArrayList<>();
		//adding elements
		number.add(10);
		number.add(30);
		number.add(20);
		for(int values : number ){
			System.out.println(values + " ");
		}
		number.remove(number.size() -  2);
		for(int values : number){
			System.out.print(values + " ");
		}
		
	}

}