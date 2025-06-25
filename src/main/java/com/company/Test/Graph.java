package com.company.Test;

import java.util.Stack;

public class Graph {
private final int MAX_VERTS=10;
private Vertex[] vertexArray;
private int[][] adjMat;
private int nVerts;
private Stack<Integer> stack;

    public Graph() {
        this.vertexArray=new Vertex[MAX_VERTS];
        this.adjMat= new int[MAX_VERTS][MAX_VERTS];
        this.nVerts=0;
        this.stack = new Stack<>();
        for(int j=0;j<MAX_VERTS;j++){
            for (int k=0;k<MAX_VERTS;k++){
                this.adjMat[j][k]=0;
            }
        }
    }

    void addVertex(char lab){
        vertexArray[nVerts++]=new Vertex(lab);
    }

    void addEdge(int start, int end){
        adjMat[start][end]= 1;
        adjMat[end][start]= 1;
    }

    void displayVertex(int v){
        System.out.println(vertexArray[v].getLab());
    }

    void dfs(){
        vertexArray[0].setWasVisited(true);
        displayVertex(0);
        stack.push(0);

        while (!stack.empty()){

            int v= getAdjUnvisitedVertex(stack.peek());
            if(v==-1){
                stack.pop();
            }else {
                vertexArray[v].setWasVisited(true);
                displayVertex(v);
                stack.push(v);
            }
        }
    }

    private int getAdjUnvisitedVertex(Integer peek) {
        for(int i =0; i<nVerts; i++){
            if(adjMat[peek][i]==1&&!vertexArray[i].isWasVisited()){
                return i;
            }
        }
        return -1;
    }
}

//2. Створити клас Graph (Граф)
//        Цей клас буде відповідати за структуру графа та реалізацію алгоритмів роботи з ним:
//
//        Поля:
//
//        MAX_VERTS: Максимальна кількість вершин.
//        vertexArray[]: Масив для зберігання об’єктів Vertex.
//        adjMat[][]: Матриця суміжності (двовимірний масив int), щоб позначати зв’язки між вершинами.
//        nVerts: Лічильник для кількості доданих вершин.
//        stack: Стек для реалізації алгоритму обходу в глибину (DFS).
//        Конструктор для ініціалізації масиву вершин, матриці суміжності, лічильника та стеку.
//
//        Методи:
//
//        addVertex(char lab): Додає нову вершину до графа.
//        addEdge(int start, int end): Додає ребро між двома вершинами, оновлюючи матрицю суміжності.
//        displayVertex(int v): Виводить мітку вершини на екран.
//        dfs(): Реалізує алгоритм обходу в глибину (DFS).
//        getAdjUnvisitedVertex(int v): Знаходить неперевірену сусідню вершину для заданої вершини.