package billing;

import model.SkiPass;

import service.NotificationService;

public class Billing {

    private final NotificationService notificationService;

    private static int totalSubscribersCount = 0;
    private static double totalRevenue = 0.0;

    //проверка
    public Billing(NotificationService notificationService) {
        if (notificationService == null) {
            throw new IllegalArgumentException("NotificationService не может быть null");
        }
        this.notificationService = notificationService;
    }
    //проверка подписки
    public void processPayment(SkiPass sub, String contact, double finalPrice) {
        if (sub == null) {
            System.out.println("[WARN] Подписка не передана");
            return;
        }
        if (finalPrice <= 0) {
            System.out.println("[WARN] Некорректная итоговая цена");
            return;
        }
        totalSubscribersCount++;
        totalRevenue += finalPrice;
        String message = "Чек на " + finalPrice + " руб. Ски-пасс: " + sub.getName();
        notificationService.sendNotification(message, contact);
    }

    public static int getTotalSubscribersCount() {
        return totalSubscribersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void printGlobalStats() {
        System.out.println("           ОТЧЁТ СИСТЕМЫ ");
        System.out.println("Всего подписок: " + totalSubscribersCount);
        System.out.printf("Общая выручка: %.2f руб.%n", totalRevenue);
    }
}