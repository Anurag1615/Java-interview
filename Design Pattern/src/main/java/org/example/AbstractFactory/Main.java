package org.example.AbstractFactory;

public class Main {
    public static void main(String[] args) {
        String plateForm = "Window";
        UIFactory ui;
        if (plateForm.equals("Window"))
            ui = new WindowFactory();
        else
            ui = new MacFactory();


        ui.createButton().render();
        ui.createCheckbox().render();

    }
}
