package com.company.Test.patterns.factory;

public class SMSNotification implements Notification{

  @Override
  public void send() {
    System.out.println("Sent sms notification");
  }
}
