package org.example.Mediator;

import java.util.*;

public interface Mediator {
    void sendMessage(String msg, User sender);

    void addUser(User user);

    void sendPrivate(String msg, User sender, User receiver);

    void blockUser(User blockBy, User toBeBlock);

    void showGroupHistory();

    void leaveGroup(User user);
}

class ChatRoom implements Mediator {
    private List<User> users = new ArrayList<>();
    private HashMap<User, Set<User>> blockedUsersMap = new HashMap<>();
    private HashMap<User, String> groupHistory = new LinkedHashMap<>();

    @Override
    public void sendMessage(String msg, User sender) {
        groupHistory.put(sender, msg);
        for (User user : users) {
            if (user != sender) {
                user.receive(msg);
            }
        }
    }

    @Override
    public void addUser(User user) {
        users.add(user);
        blockedUsersMap.put(user, new HashSet<>());
    }

    public void sendPrivate(String msg, User sender, User receiver) {
        if (blockedUsersMap.getOrDefault(receiver, new HashSet<>()).contains(sender)) {
            System.out.println(sender.getName() + " You can not send msg to " + receiver.getName());
            return;
        }

        receiver.receive(sender.getName() + " (private): " + msg);
    }

    public void showGroupHistory() {
        groupHistory.forEach((k, v) ->
        {
            System.out.println(k.getName() + " send " + v);
        });
    }

    @Override
    public void leaveGroup(User user) {
        System.out.println(user.getName() + " left the group");
        users.remove(user);
    }

    @Override
    public void blockUser(User blockBy, User toBeBlock) {
        System.out.println(blockBy.getName() + " Block " + toBeBlock.getName());
        blockedUsersMap.get(blockBy).add(toBeBlock);
    }

    public static void main(String[] args) {

        Mediator mediator = new ChatRoom();

        User a = new User("A", mediator);
        User b = new User("B", mediator);
        User c = new User("C", mediator);
        User d = new User("D", mediator);

        mediator.addUser(a);
        mediator.addUser(b);
        mediator.addUser(c);
        mediator.addUser(d);


//        a.send("Hi Everyone");
//        System.out.println("===========================================");
//        b.send("Hi");
//        System.out.println("===========================================");
//        a.sendPrivate("Hi Dear", c);
//        System.out.println("===========================================");
//        c.blockUser(a);
//        System.out.println("===========After Block================================");
//        a.sendPrivate("Hi Dear", c);
//
//        System.out.println("==========Group History=================================");
//        mediator.showGroupHistory();
//        a.leaveGroup();
//        System.out.println("======After A left the group=====================================");
//        b.send("Hi");


        HashMap<String, ChatRoom> chatRooms = new HashMap<>();
        chatRooms.put("Mission", new ChatRoom());
        chatRooms.put("College", new ChatRoom());
        Mediator missionGroup = chatRooms.get("Mission");
        Mediator collegeGroup = chatRooms.get("College");
        missionGroup.addUser(a);
        missionGroup.addUser(b);
        collegeGroup.addUser(c);
        collegeGroup.addUser(d);
        collegeGroup.addUser(a);
        a.send("Hi ",missionGroup);



    }
}