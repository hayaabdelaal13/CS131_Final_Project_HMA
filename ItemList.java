import java.util.ArrayList;
public class ItemList<T extends MenuItem> {
	private ArrayList<T> items = new ArrayList<>();
	
	public void add(T item) {
		items.add(item);
	}
	
	public T remove(int index) {
		return items.remove(index);
	}
	public T get(int index) {
		return items.get(index);
	}
	public int size() {
		return items.size();
	}
	public double getTotalPrice() {
		double total = 0.0;
		for (int i = 0; i < size(); i++) {
			total = total + get(i).getItemPrice();
		}
		return total;
	}
}
