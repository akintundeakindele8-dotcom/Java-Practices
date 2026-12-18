public class ChristmasSong2{
	public static void toPrintFirstLine(int number){
		System.out.printf("On the %d day of Christmas\n", number);
		System.out.print("My true love gave to me\n");
	}
	public static String[] toPrintLyricSong(){
		String[] lyrics = {"A partridge in a pear tree", "Two turtle doves", "Three French hens", "Four calling birds", "Five golden rings", "Six geese a-laying", "Seven swans a-swimming", "Eight maids a-milking", "Nine ladies dancing", "Ten lords a-leaping", "Eleven pipers piping", "Twelve drummers drumming"};
		return lyrics;
	}
		public static void main(String[] args){
		for(int index = 0; index < toPrintLyricSong().length ; index++){
			toPrintFirstLine(index + 1);
			for(int lyricIndex = 0; lyricIndex <= index ; lyricIndex++){
				System.out.print(toPrintLyricSong()[index - lyricIndex]);
				
				System.out.println();
			}
			System.out.println();	
		}		
	}
}