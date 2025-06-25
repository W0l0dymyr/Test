package com.company.Test.patterns.factory;

public class PushNotification implements Notification{

  @Override
  public void send() {
    System.out.println("Sent push notification");
  }
}
