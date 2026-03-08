public class User {
    private final String name;
    private final IMediator mediator;

    public User(String name, IMediator mediator) {
        this.name     = name;
        this.mediator = mediator;
    }

    public String getName() { return name; }

    public void send(String message) {
        mediator.sendMessage(message, this);
    }

    public void sendPrivate(String message, String to) {
        mediator.sendPrivateMessage(message, this, to);
    }

    public void receive(String message) {
        System.out.println("  " + name + " получил: " + message);
    }
}
