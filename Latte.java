
public class Latte extends HotDrink {
	private String milkType;
	private boolean isSweetened;
	
	public Latte(String itemName, double itemPrice, String drinkSize, String milkType, boolean isSweetened) {
		super(itemName, itemPrice, drinkSize);
		this.milkType = milkType;
		this.isSweetened = isSweetened;
	}
	public String getMilkType() {
		return milkType;
	}
	public boolean getIsSweetened() {
		return isSweetened;
	}
	@Override
	public String toString() {
		if (isSweetened) {
			return super.toString() + ", Milk: " + milkType + ", Sweetened.";
		}
		else {
			return super.toString() + ", Milk: " +milkType;
		}
	}
}
