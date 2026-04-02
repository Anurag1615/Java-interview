package org.example.Command;

import java.util.*;

interface Device {
    void On();

    void OFF();
}

public class Light implements Device {

    @Override
    public void On() {
        System.out.println("Light On");
    }

    @Override
    public void OFF() {
        System.out.println("Light off");
    }
}

class Fan implements Device {

    @Override
    public void On() {
        System.out.println("Fan On");
    }

    @Override
    public void OFF() {
        System.out.println("Fan off");
    }
}

class AC implements Device {

    @Override
    public void On() {
        System.out.println("AC On");
    }

    @Override
    public void OFF() {
        System.out.println("AC off");
    }
}


class OnCommand implements Command {
    Device device;

    OnCommand(Device device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.On();
    }

    @Override
    public void undo() {
        device.OFF();
    }


}

class OFFCommand implements Command {
    Device device;

    OFFCommand(Device device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.OFF();
    }

    @Override
    public void undo() {
        device.On();
    }


}

class MacroCommand implements Command {
    List<Command> commandList;

    MacroCommand(List<Command> commandList) {
        this.commandList = commandList;
    }

    @Override
    public void execute() {
        for (Command c : commandList)
            c.execute();
    }

    @Override
    public void undo() {
        for (Command c : commandList)
            c.undo();
    }


}


class RemoteControl {


    Map<Integer, Command> buttons = new HashMap<>();

    private final Stack<Command> history = new Stack<>();
    Queue<Command> queue = new LinkedList<>();

//    RemoteControl(Command command) {
//        this.command = command;
//    }


    public void setCommand(Command command,int button) {
        buttons.put(button,command);
    }

    public void presButton(int button) {
      Command command= buttons.get(button);
      if(command!=null) {
          command.execute();
          history.push(command);
      }
    }

    public void undo() {
        if (!history.isEmpty()) {
            Command popCommand = history.pop();
            popCommand.undo();
        }
    }


    public void schedule(Command command) {
        queue.add(command);
    }

    public void runSchedule() {
        for (Command c : queue) {
            c.execute();
            history.push(c);
        }
    }

    public void showHistory() {

        System.out.println("==========================================");
        for (Command c : history) {
            System.out.println(c.getClass().getSimpleName());
        }
        System.out.println("==========================================");
    }

    public static void main(String[] args) {
        OnCommand light = new OnCommand(new Light());
        OFFCommand light2 = new OFFCommand(new Light());
        RemoteControl remoteControl = new RemoteControl();
        remoteControl.setCommand(light,1);
        remoteControl.presButton(1);
        remoteControl.setCommand(light2,2);
        remoteControl.presButton(2);

        remoteControl.showHistory();
        List<Command>list=new ArrayList<>();
        list.add(light2);
        list.add(new OFFCommand(new AC()));
        list.add(new OFFCommand(new Fan()));
        MacroCommand macroCommand=new MacroCommand(list);
        remoteControl.setCommand(macroCommand,0);
        remoteControl.presButton(0);

    }

}
