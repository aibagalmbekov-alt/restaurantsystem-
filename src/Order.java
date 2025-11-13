public class Order {
    private String mainDish;
    private String drink;
    private boolean takeaway;

    public Order(String mainDish, String drink, boolean takeaway) {
        this.mainDish = mainDish;
        this.drink = drink;
        this.takeaway = takeaway;
    }

    public void showOrder() {
        System.out.println("Order details:");
        System.out.println("Main dish: " + mainDish);
        System.out.println("Drink: " + drink);
        System.out.println("Takeaway: " + (takeaway ? "Yes" : "No"));
    }
}
