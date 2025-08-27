package Structural.mediator;

import java.util.ArrayList;
import java.util.List;

class ChatMediatorImpl implements ChatMediator {
    private List<User> users = new ArrayList<>();

    @Override
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            // Don’t send message to self
            if (user != sender) {
                user.receive(message);
            }
        }
    }
}
