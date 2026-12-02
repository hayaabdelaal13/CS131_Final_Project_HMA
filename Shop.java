
public class Shop {
	private static final double TAX_RATE = 0.06;
    private Menu menu;
    private Customer customer;
    private ItemList<MenuItem> orderItems = new ItemList<>();
    
    public Shop(Customer customer) {
        this.menu = new Menu();
        this.customer = customer;
    }
    
    public void showMenu() {
        menu.printMenu();
    }
    
    public boolean addItem(int number) {
        MenuItem item = menu.getItem(number);
        if (item == null) {
            return false;
        }
        orderItems.add(item);
        System.out.println("Added: " + item);
        return true;
    }
    
    public void showOrder() {
        if (orderItems.size() == 0) {
            System.out.println("Your order is empty.");
            return;
        }
        System.out.println("------ YOUR ORDER ------");
        for (int i = 0; i < orderItems.size(); i++) {
            System.out.println((i + 1) + ". " + orderItems.get(i));
        }
    }
    
    public boolean removeItem(int number) {
        if (number < 1 || number > orderItems.size()) {
            return false;
        }
        System.out.println("Removed: " + orderItems.remove(number - 1));
        return true;
    }

    public boolean isOrderEmpty() {
        return orderItems.size() == 0;
    }
    
    public double getSubtotal() {
        return orderItems.getTotalPrice();
    }

    public double getDiscount() {
        return getSubtotal() * customer.getDiscountRate();
    }

    public double getTax() {
        return (getSubtotal() - getDiscount()) * TAX_RATE;
    }

    public double getTotal() {
        return getSubtotal() - getDiscount() + getTax();
    }
    
    public ItemList<MenuItem> getOrderItems() {
        return orderItems;
    }

    public Customer getCustomer() {
        return customer;
    }
    
    public void checkout() {
        Receipt receipt = new Receipt(this);
        receipt.print();
    }
}
