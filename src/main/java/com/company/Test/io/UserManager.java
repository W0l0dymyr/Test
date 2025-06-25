package com.company.Test.io;

//        Створити клас UserManager:
//
//        Повинен мати наступні методи:
//        void addUser(User user) - додає користувача до колекції.
//        void removeUser(int id) - видаляє користувача з колекції за його ID.
//        void saveUsersToFile(String filename) - зберігає всіх користувачів у файл (використовуй ObjectOutputStream).
//        void loadUsersFromFile(String filename) - завантажує користувачів з файлу (використовуй ObjectInputStream).
//        void printAllUsers() - виводить всіх користувачів у консоль у відформатованому вигляді (використовуй клас Formatter).
//        Забезпечити можливість зберігати та завантажувати дані у двох різних форматах:
//
//        Використовуй два різних класи для серіалізації та десеріалізації користувачів:
//        DefaultUserSerializer - використовуй Serializable для серіалізації.
//        CustomUserSerializer - використовуй Externalizable для серіалізації.
//        Сканування даних користувачів з файлу:
//
//        Реалізуй метод у класі UserManager, який сканує дані користувачів з текстового файлу (.txt), використовуючи Scanner, і додає користувачів до системи.
//        Протестувати роботу програми:
//
//        Створи main метод для тестування всіх функцій:
//        Додай кількох користувачів у систему.
//        Збережи користувачів у файл у двох форматах (через обидва методи серіалізації).
//        Завантаж користувачів з файлу.
//        Видали користувача з системи.
//        Виведи всіх користувачів у відформатованому вигляді.
//        Додаткові питання:
//        Поясни, навіщо використовувати transient під час серіалізації об'єктів.
//        Які переваги має використання Externalizable у порівнянні з Serializable?
//        Як Formatter допомагає у форматуванні виводу в Java?
//        В чому різниця між Byte Streams та Character Streams?

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserManager {
String filename="users.ser";
    private List<User> users;

    public UserManager() {
        this.users = new ArrayList<>();
    }

    void addUser(User user){
        users.add(user);
        saveUsersToFile(filename);
    }
       void removeUser(int id){
           users.removeIf(u -> u.getId() == id);
        saveUsersToFile(filename);
       }
        void saveUsersToFile(String filename){
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(filename))){
            outputStream.writeObject(users);
//            for(User u:users){
//                outputStream.writeObject(u);
//            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        }
        void loadUsersFromFile(String filename){
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(filename))){
            users= (List<User>) objectInputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        }


        void printAllUsers() {
        loadUsersFromFile(filename);
        for(User u:users){
            System.out.println(u.toString());
        }
        }
}
