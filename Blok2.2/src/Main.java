import billing.Billing;
import model.CorporateSubscription;
import model.Instructor;
import model.UserSubscription;
import service.NotificationService;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class Main {

    public static void main(String[] args) {

        //Billing с SMS
        NotificationService sms = new SmsNotification();
        Billing billingSms = new Billing(sms);

        Instructor instructor = new Instructor("Pasha", 1000.0);
        UserSubscription userSub = new UserSubscription("Day Pass", 3000.0, "1day");
        double userPrice = userSub.calculateBillingPrice();
        billingSms.processPayment(userSub, "+79117197399", userPrice);

        System.out.println("Физлицо + инструктор (без часов): " + userSub.hireInstructor(instructor));
        System.out.println("Физлицо + инструктор (3 часа): " + userSub.hireInstructor(instructor, 3));

        //Billing с Email
        NotificationService email = new EmailNotification();
        Billing billingEmail = new Billing(email);

        CorporateSubscription corpSub = new CorporateSubscription("Corporate 3days", 3000.0, "3days", 5);
        double corpPrice = corpSub.calculateBillingPrice();
        billingEmail.processPayment(corpSub, "corp@company.com", corpPrice);
        System.out.println("Промокод юрлицу: " + corpSub.applyPromoCode(10));

        System.out.println("Юрлицо + инструктор (без часов): " + corpSub.hireInstructor(instructor));
        System.out.println("Юрлицо + инструктор (2 часа): " + corpSub.hireInstructor(instructor, 2));

        //(валидации)
        billingEmail.processPayment(userSub, "some-email", userPrice);          // плохой email
        billingSms.processPayment(corpSub, "7641513", corpPrice);                // плохой SMS
        UserSubscription badPrice = new UserSubscription("Bad", -500.0, "morning"); // цена <= 0
        CorporateSubscription badLic = new CorporateSubscription("BadCorp", 1000.0, "1day", 0); // лицензий < 1

        //Глобальная статистика
        Billing.printGlobalStats();
    }
}