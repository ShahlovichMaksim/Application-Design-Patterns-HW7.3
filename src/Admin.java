public class Admin extends User {
    public Admin(String name, IMediator mediator) {
        super(name, mediator);
    }

    public void broadcast(String message) {
        System.out.println("[ADMIN BROADCAST от " + getName() + "]: " + message);
        send("[Объявление]: " + message);
    }
}
