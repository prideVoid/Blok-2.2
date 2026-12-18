package service.impl;

import service.NotificationService;

public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {
        if (!recipient.contains("@") || !recipient.contains(".")) {
            System.out.println("[EMAIL] ОШИБКА: некорректный адрес '" + recipient + "'");
            return;
        }
        System.out.println("[EMAIL] На адрес " + recipient + " отправлено письмо: " + message);
    }
}