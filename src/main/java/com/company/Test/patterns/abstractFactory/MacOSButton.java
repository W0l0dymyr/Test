package com.company.Test.patterns.abstractFactory;

public class MacOSButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering a MacOS Button.");
    }
}