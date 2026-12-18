package service.impl;

import service.NotificationService;

public class SmsNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {
        boolean validPrefix = recipient.startsWith("+7") || recipient.startsWith("8");
        boolean validLength = recipient.length() >= 11;
        if (!validPrefix || !validLength) {
            System.out.println("[SMS] ОШИБКА: некорректный номер '" + recipient + "'");
            return;
        }
        System.out.println("[SMS] На номер " + recipient + " отправлено сообщение: " + message);
    }
}