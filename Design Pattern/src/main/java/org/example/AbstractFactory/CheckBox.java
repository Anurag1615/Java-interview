package org.example.AbstractFactory;

public interface CheckBox {
    void render();
}

class WindowCheckBox implements CheckBox {

    @Override
    public void render() {
        System.out.println("Window checkBox is created");
    }
}

class MacCheckBox implements CheckBox {

    @Override
    public void render() {
        System.out.println("Mac checkBox is created");
    }
}