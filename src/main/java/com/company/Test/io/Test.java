package com.company.Test.io;

import java.io.*;

public class Test {
    public static void main(String[] args) {
        String s = "Написать класс, который копирует содержимое из одного файла в другой.\n" +
                "Используем классы BufferedReader, FileReader, BufferedWriter, FileWriter.";

        File file = new File("C:\\Users\\hpgda\\Downloads\\StepByStep\\Test\\src\\main\\resources\\hello.txt");
        File file1 = new File("hello1.txt");

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
             BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file1))){
            String str=null;
            while ((str=bufferedReader.readLine())!=null){
                bufferedWriter.write(str);
                bufferedWriter.newLine();
            }
        }catch (IOException exception){
            System.out.println(  exception.getMessage());
        }
    }
}
