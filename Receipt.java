
public class Receipt {
	private Shop shop;

    public Receipt(Shop shop) {
        this.shop = shop;
    }

    public void print() {
        Customer customer = shop.getCustomer();
        ItemList<MenuItem> items = shop.getOrderItems();

        System.out.println();
        System.out.println("========== RECEIPT ==========");
        System.out.println("Customer: " + customer.getName());
        System.out.println("-----------------------------");

        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }

        System.out.println("-----------------------------");
        System.out.println("Subtotal: $" + String.format("%.2f", shop.getSubtotal()));

        if (customer.getIsMember()) {
            System.out.println("Member discount: -$" + String.format("%.2f", shop.getDiscount()));
        }

        System.out.println("Tax: $" + String.format("%.2f", shop.getTax()));
        System.out.println("Total: $" + String.format("%.2f", shop.getTotal()));
        System.out.println("=============================");
    }
}
