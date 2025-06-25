package com.company.Test.patterns.abstractFactory;

public class WindowsCheckbox implements CheckBox {
    @Override
    public void render() {
        System.out.println("Rendering a Windows Checkbox.");
    }
}