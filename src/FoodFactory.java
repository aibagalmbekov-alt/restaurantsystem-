public class FoodFactory {
    public Food createFood(String type) {
        return switch (type.toLowerCase()) {
            case "pizza" -> new Pizza();
            case "burger" -> new Burger();
            case "pasta" -> new Pasta();
            case "drink" -> new Drink();
            default -> null;
        };
    }
}
