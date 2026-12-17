public class Car{
	private String model;
	private int year;
	private double price;
	private double discount;
	private double newPrice;
	public Car(String model, int year, double price){
		this.model = model;
		this.year = year;
		this.price = price;	
	}
	public void getModel(String model){
		this.model = model;
	}
	public String setModel(){
		return model;
	}
	public void getYear(int year){
		this.year = year;
	}
	public int setYear(){
		return year;
	}
	public void getPrice(double price){
		this.price = price;
	}
	public double setPrice(){
		return price;
	}
	public void getDiscount(double discount){
		this.discount = discount;
	}
	public double setDicount(){
		return discount;
	}
	public void getNewPrice(double discount){
		this.newPrice = setPrice() - (setPrice() * discount);
	}
	public double setNewPrice(){
		return newPrice;
	}
}
