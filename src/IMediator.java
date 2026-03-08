public interface IMediator {
    void sendMessage(String message, User sender);
    void sendPrivateMessage(String message, User sender, String recipientName);
    void addUser(User user);
    void removeUser(User user);
}
