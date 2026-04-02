package org.example.AbstractFactory;

public class WindowFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public CheckBox createCheckbox() {
        return new WindowCheckBox();
    }
}
