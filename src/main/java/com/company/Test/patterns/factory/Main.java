package com.company.Test.patterns.factory;

import java.util.Scanner;

public class Main {

  //Патерн "Factory" (фабрика) — це один із найпоширеніших патернів
  // проектування в об'єктно-орієнтованому програмуванні.
  // Його основна мета — спростити створення об'єктів, делегуючи цю
  // відповідальність спеціальним класам (фабрикам).

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter notification type (email, sms, push): ");
    String type = scanner.nextLine().trim().toLowerCase();

    NotificationFactory factory;

    switch (type) {
      case "email":
        factory = new EmailNotificationFactory();
        break;
      case "sms":
        factory = new SMSNotificationFactory();
        break;
      case "push":
        factory = new PushNotificationFactory();
        break;
      default:
        System.out.println("Unknown notification type");
        return;
    }

    Notification notification = factory.createNotification();
    notification.send();
  }
}
