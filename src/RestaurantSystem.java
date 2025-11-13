public class RestaurantSystem {

    private final FoodFactory factory = new FoodFactory();
    private final OrderManager manager = new OrderManager();

    public RestaurantSystem() {
        manager.addObserver(new Chef());
        manager.addObserver(new Waiter());
    }

    public String processOrder(String foodType) {
        Food food = factory.createFood(foodType);
        if (food == null) return " Sorry, we don’t serve " + foodType;

        food.prepare();

        Order order = new OrderBuilder()
                .setMainDish(foodType)
                .setDrink("Cola")
                .setTakeaway(false)
                .build();

        manager.newOrder(foodType);
        return "" + foodType + " ordered successfully!";
    }
}
