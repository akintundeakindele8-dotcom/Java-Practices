public class Clock{
	private int hour;
	private int minutes;
	private int seconds;
	private String time;
	public Clock(int hour, int minutes, int seconds){
		this.hour = hour;
		this.minutes = minutes;
		this.seconds = seconds;
	}
		public void getHour(int hour){
			if(hour > 23 || hour < 0){
				this.hour = 0;		
			}
		}
		public int setHour(){
			return hour;
		}

		public void getMinutes(int minutes){
			if(minutes > 60|| minutes < 0){
				this.minutes = 0;		
			}
		}
		public int setMinutes(){
			return minutes;
		}
		
		public void getSeconds(int seconds){
			if(seconds > 60|| seconds < 0){
				this.seconds = 0;		
			}
		}
		public int setSeconds(){
			return seconds;
		 
		}
		
			
}