import java.util.*;
public class ChatRoom implements IMediator {
    private final List<User> users = new ArrayList<>();

    @Override
    public void addUser(User user) {
        users.add(user);
        for (User u : users) {
            if (u != user)
                u.receive("[Система] " + user.getName() + " присоединился к чату");
        }
    }

    @Override
    public void removeUser(User user) {
        if (!users.remove(user)) return;
        for (User u : users)
            u.receive("[Система] " + user.getName() + " покинул чат");
    }

    @Override
    public void sendMessage(String message, User sender) {
        if (!users.contains(sender))
            throw new IllegalStateException(
                    sender.getName() + " не является участником чата!");
        for (User u : users) {
            if (u != sender)
                u.receive("[" + sender.getName() + "] " + message);
        }
    }

    @Override
    public void sendPrivateMessage(String message, User sender, String recipientName) {
        if (!users.contains(sender))
            throw new IllegalStateException(
                    sender.getName() + " не является участником чата!");
        User recipient = null;
        for (User u : users) {
            if (u.getName().equals(recipientName)) { recipient = u; break; }
        }
        if (recipient == null)
            throw new IllegalArgumentException(
                    "Пользователь " + recipientName + " не найден");
        recipient.receive("[Личное от " + sender.getName() + "] " + message);
    }
}
