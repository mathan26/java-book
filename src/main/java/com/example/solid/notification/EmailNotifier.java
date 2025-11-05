package com.example.solid.notification;

public class EmailNotifier implements Notifier {
    @Override
    public void notify(String to, String subject, String body) {
        System.out.println("[EMAIL] to=" + to + " subject=" + subject + " body=" + body);
    }
}


