
public abstract class Drink extends MenuItem{
	private String drinkSize;
	
	public Drink(String itemName, double itemPrice, String drinkSize) {
		super(itemName, itemPrice);
		this.drinkSize = drinkSize;
	}
	public String getDrinkSize() {
		return drinkSize;
	}
	@Override
	public String toString() {
		return super.toString() + ", " + drinkSize;
	}
}	
	
