package com.company.Test.patterns.abstractFactory;

public class Client {
    private Button button;
    private CheckBox checkbox;

    //Патерн "Abstract Factory" (абстрактна фабрика) є розширенням патерну "Factory Method"
    // і дозволяє створювати сімейства пов'язаних або залежних об'єктів,
    // не вказуючи їх конкретні класи. Це особливо корисно, коли система має бути
    // незалежною від способу створення, композиції та представлення об'єктів.


    public Client(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.render();
        checkbox.render();
    }

    public static void main(String[] args) {
        GUIFactory factory;

        // Залежно від системи, ми можемо вибрати відповідну фабрику
        String os = "Windows"; // або "MacOS"
        if (os.equals("Windows")) {
            factory = new WindowsFactory();
        } else {
            factory = new MacOSFactory();
        }

        Client client = new Client(factory);
        client.renderUI();
    }
}
