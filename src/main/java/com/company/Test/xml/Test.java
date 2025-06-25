package com.company.Test.xml;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.StringReader;
import java.io.StringWriter;

public class Test {
    public static void main(String[] args) {
////////////////////////////// SERIALIZATION
        try {
            // Створюємо об'єкт
            Person person = new Person("John Doe", 30);

            // Створюємо контекст JAXB для класу Person
            JAXBContext context = JAXBContext.newInstance(Person.class);

            // Створюємо об'єкт Marshaller для серіалізації
            Marshaller marshaller = context.createMarshaller();

            // Форматуємо вихід для кращої читабельності
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            // Серіалізуємо об'єкт у XML і зберігаємо у StringWriter
            StringWriter writer = new StringWriter();
            marshaller.marshal(person, writer);

            // Виводимо XML на екран
            System.out.println(writer.toString());
        } catch (JAXBException e) {
            e.printStackTrace();
        }
////////////////////// DESERIALIZATION
        try {
            // XML рядок
            String xml = "<Person><name>John Doe</name><age>30</age></Person>";

            // Створення JAXB контексту
            JAXBContext context = JAXBContext.newInstance(Person.class);

            // Створення Unmarshaller
            Unmarshaller unmarshaller = context.createUnmarshaller();

            // Десеріалізація XML рядка в об'єкт
            StringReader reader = new StringReader(xml);
            Person person = (Person) unmarshaller.unmarshal(reader);

            System.out.println("Name: " + person.getName());
            System.out.println("Age: " + person.getAge());
        } catch (JAXBException e) {
            e.printStackTrace();
        }


    }
}