package com.company.Test;

public class Vertex {
 private char lab;
 private boolean wasVisited;

    public Vertex(char lab) {
        this.lab = lab;
        wasVisited=false;
    }

    public char getLab() {
        return lab;
    }

    public void setLab(char lab) {
        this.lab = lab;
    }

    public boolean isWasVisited() {
        return wasVisited;
    }

    public void setWasVisited(boolean wasVisited) {
        this.wasVisited = wasVisited;
    }
}

//1. Створити клас Vertex (Вершина)
//        Цей клас представлятиме вершину графа:
//
//        Поле для зберігання мітки вершини (наприклад, char label).
//        Логічне поле для позначення того, чи була вершина відвідана (boolean wasVisited).
//        Конструктор для ініціалізації мітки та встановлення початкового стану wasVisited в false.
//        Геттери та сеттери для доступу до мітки та стану відвідування.