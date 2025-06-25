package com.company.Test.io;

import java.io.*;

public class Test {
    public static void main(String[] args) {

      File file = new File("hello1.txt");

      try (InputStream inputStream = new FileInputStream(file)){
          int i;
          while ((i=inputStream.read())!=-1){
              System.out.println((char) i);
          }
      }catch (IOException e){
          e.printStackTrace();
      }
    }
}
