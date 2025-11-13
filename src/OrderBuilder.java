public class OrderBuilder {
    private String mainDish;
    private String drink;
    private boolean takeaway;

    public OrderBuilder setMainDish(String mainDish) {
        this.mainDish = mainDish;
        return this;
    }

    public OrderBuilder setDrink(String drink) {
        this.drink = drink;
        return this;
    }

    public OrderBuilder setTakeaway(boolean takeaway) {
        this.takeaway = takeaway;
        return this;
    }

    public Order build() {
        return new Order(mainDish, drink, takeaway);
    }
}
