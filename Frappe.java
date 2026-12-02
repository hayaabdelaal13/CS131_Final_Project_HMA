
public class Frappe extends IcedDrink{
	private boolean hasWhippedCream;
	
	public Frappe(String itemName, double itemPrice, String drinkSize, boolean hasWhippedCream) {
		super(itemName, itemPrice, drinkSize);
		this.hasWhippedCream = hasWhippedCream;
	}
	public boolean getHasWhippedCream() {
		return hasWhippedCream;
	}
	@Override
    public String toString() {
        if (hasWhippedCream) {
            return super.toString() + ", whipped cream";
        } else {
            return super.toString();
        }
    }
}
