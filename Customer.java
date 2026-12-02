
public class Customer {
	private String name;
	private boolean isMember;
	
	public Customer(String name, boolean isMember) {
		this.name = name;
		this.isMember = isMember;
	}
	public String getName() {
		return name;
	}
	public boolean getIsMember() {
		return isMember;
	}
	public double getDiscountRate() {
		if (isMember) {
			return 0.10;
		}
		else {
			return 0.0;
		}
	}
}
