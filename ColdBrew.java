
public class ColdBrew  extends IcedDrink {
	private boolean isSweetened;
	
	public ColdBrew(String itemName, double itemPrice, String drinkSize, boolean isSweetened) {
		super(itemName, itemPrice, drinkSize);
		this.isSweetened = isSweetened;
	}

	public boolean getIsSweetened() {
		return isSweetened;
	}
	@Override
	public String toString() {
		if (isSweetened) {
			return super.toString() + ", sweetened";
		}
		else {
			return super.toString(); 
		}
	}
}
