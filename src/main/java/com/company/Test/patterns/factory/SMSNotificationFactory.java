package com.company.Test.patterns.factory;

public class SMSNotificationFactory extends NotificationFactory{

  @Override
  public Notification createNotification() {
    return new SMSNotification();
  }
}
