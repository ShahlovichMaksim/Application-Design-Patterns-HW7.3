public class Main {
    public static void main(String[] args) {
        ChatRoom chat = new ChatRoom();
        User alice    = new User("Алиса", chat);
        User bob      = new User("Боб", chat);
        Admin admin   = new Admin("Модератор", chat);

        chat.addUser(alice);
        chat.addUser(bob);
        chat.addUser(admin);

        alice.send("Привет всем!");
        bob.sendPrivate("Привет, Алиса!", "Алиса");
        admin.broadcast("Добро пожаловать в чат!");

        chat.removeUser(bob);
        alice.send("Боб ушёл?");

        try {
            bob.send("Я не в чате!");
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
