package com.company.Test.localizationInternatiolization;

import java.util.Locale;
import java.util.ResourceBundle;

public class Test {
    public static void main(String[] args) {
        Locale locale = new Locale("fr", "FR");
        ResourceBundle resourceBundle =  ResourceBundle.getBundle("greetings",locale);
        System.out.println(resourceBundle.getString("bye"));
    }
}
