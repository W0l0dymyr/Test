package com.company.Test.patterns.abstractFactory;

public class MacOSCheckbox implements CheckBox {
    @Override
    public void render() {
        System.out.println("Rendering a MacOS Checkbox.");
    }
}