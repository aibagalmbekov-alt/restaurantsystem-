public class Waiter implements Observer {
    @Override
    public void update(String message) {
        System.out.println(" Waiter received: " + message);
    }
}
