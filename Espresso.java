
public class Espresso extends HotDrink {
	private int shots;
	
	public Espresso(String itemName, double itemPrice, String drinkSize, int shots) {
		super(itemName, itemPrice, drinkSize);
		this.shots = shots;
	}
	public int getShots() {
		return shots;
	}
	@Override
	public String toString() {
		if (shots == 1) {
			return super.toString() + ", 1 shot";
		}
		else {
			return super.toString() + ", " + shots + " shots";
		}
	}
}
