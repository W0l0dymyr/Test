package com.company.Test.patterns.builder;


//Патерн Builder дозволяє створювати складні об'єкти поетапно,
// відокремлюючи конструкцію об'єкта від його представлення.
// Це особливо корисно, коли об'єкт має багато параметрів,
// де деякі з них можуть бути необов'язковими, або коли потрібно
// створити об'єкти з різними комбінаціями параметрів.

public class Car {
    private final String make; // Виробник
    private final String model; // Модель
    private final int year; // Рік випуску
    private final String color; // Колір

    // Конструктор доступний тільки для Builder
    private Car(CarBuilder builder) {
        this.make = builder.make;
        this.model = builder.model;
        this.year = builder.year;
        this.color = builder.color;
    }

    @Override
    public String toString() {
        return "Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                '}';
    }

    // Статичний клас Builder
    public static class CarBuilder {
        private final String make; // Виробник
        private final String model; // Модель
        private int year; // Рік випуску
        private String color; // Колір

        // Конструктор для обов'язкових полів
        public CarBuilder(String make, String model) {
            this.make = make;
            this.model = model;
        }

        // Метод для необов'язкового поля
        public CarBuilder year(int year) {
            this.year = year;
            return this;
        }

        // Метод для необов'язкового поля
        public CarBuilder color(String color) {
            this.color = color;
            return this;
        }

        // Метод для створення об'єкта Car
        public Car build() {
            return new Car(this);
        }
    }
}