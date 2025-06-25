package com.company.Test.patterns.factory;

public class EmailNotification implements Notification{

  @Override
  public void send() {
    System.out.println("Sent email notification");
  }
}
