package org.example.Mediator;

public class User {
    String name;
    Mediator mediator;

    public User(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public void send(String message) {
        System.out.println(this.name + " Send message  message in ChatRoom");
        mediator.sendMessage(message, this);
    }


    public void sendPrivate(String message, User receiver) {
        System.out.println(this.name + " Send message private message To " + receiver.name);
        mediator.sendPrivate(message, this, receiver);
    }

    public void receive(String message) {
        System.out.println(name + " received: " + message);
    }

    public void blockUser(User toBeBlock) {
        mediator.blockUser(this, toBeBlock);
    }

    public void leaveGroup() {
        mediator.leaveGroup(this);
    }

    public String getName() {
        return name;
    }

    public void send(String hi, Mediator missionGroup) {

    }
}