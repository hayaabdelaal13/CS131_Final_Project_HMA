
public class Menu {
	private ItemList<MenuItem> items = new ItemList<>();
	
	public Menu() {
		items.add(new Latte("Latte", 4.50, "Medium", "Whole", false));
		items.add(new Latte("Vanilla Latte", 4.95,"Medium", "Oat", true));
		items.add(new Espresso("Espresso", 3.00, "Small", 2));
        items.add(new ColdBrew("Cold Brew", 4.00, "Medium", false));
        items.add(new ColdBrew("Sweet Cold Brew", 4.25, "Medium", true));
        items.add(new Frappe("Vanilla Frappe", 4.50, "Medium", true));
        items.add(new Frappe("Mocha Frappe", 4.80, "Medium", false));
        items.add(new Pastry("Muffin", 3.25, "Blueberry"));
        items.add(new Pastry("Muffin", 3.25, "Chocolate"));
	}
	
	public void printMenu() {
        System.out.println("------ MENU ------");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
	}
	
	public MenuItem getItem(int number) {
	    if (number < 1 || number > items.size()) {
	        return null;
	    }
	    return items.get(number - 1);
	}
}
