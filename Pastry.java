
public class Pastry extends MenuItem {
	private String flavor;
	
	public Pastry(String itemName, double itemPrice, String flavor) {
		super(itemName, itemPrice);
		this.flavor = flavor;
	}
	public String getFlavor() {
		return flavor;
	}
	@Override
    public String toString() {
        return super.toString() + ", " + flavor;
    }
}
