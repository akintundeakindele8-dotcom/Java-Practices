public class PetrolPurchase{
	private String location;
	private String petrolType;
	private int petrolQuantity;
	private double price;
	private double discount;
	private double purchase;
	public PetrolPurchase(String location, String petrolType, double price, double discount){
		this.location = location;
		this.petrolType = petrolType;
		this.price = price;
		this.discount = discount;
	}
	public PetrolPurchase(String location, String petrolType){
		this.location = location;
		this.petrolType = petrolType;
		
	}

	public void setName(String name){
		name = location;
	}
	public String getName(){
		return location;
	}
	public void setType(String type){
		type = petrolType;
	}
	public String getType(){
		return petrolType;
	}
	public void setQuantity(int quantity){
		quantity = petrolQuantity;
	}
	public int getQuantity(){
		return petrolQuantity;
	}
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return price;
	}
	public void setdiscount(double discount){
		this.discount = discount;
	}
	public double getDiscount(){
		return discount;
	}
	public double getPurchaseAmount(){
		return purchase;
	}
	public void setPurchaseAmount(int amount){
		double newPrice = getPrice() - (getPrice() * getDiscount());
		this.purchase = amount * newPrice;
	}
}	