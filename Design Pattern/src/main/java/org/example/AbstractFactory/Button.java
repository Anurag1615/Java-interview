package org.example.AbstractFactory;

public interface Button {

    void render();
}


class WindowsButton implements Button
{

    @Override
    public void render() {
        System.out.println("Window button is created");
    }
}
class MacButton implements Button
{

    @Override
    public void render() {
        System.out.println("Mac button is created");
    }
}
