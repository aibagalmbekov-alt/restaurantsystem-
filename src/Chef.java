public class Chef implements Observer {
    @Override
    public void update(String message) {
        System.out.println(" Chef received: " + message);
    }
}
