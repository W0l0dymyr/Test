package com.company.Test.patterns.factory;

public class EmailNotificationFactory  extends NotificationFactory{

  @Override
  public Notification createNotification() {
    return new EmailNotification();
  }
}
