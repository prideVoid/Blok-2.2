package model;

public class CorporateSubscription extends SkiPass {

    private final int activeLicensesCount;
    //корпоративная подписка
    public CorporateSubscription(String name, double basePrice, String tariff, int activeLicensesCount) {
        super(name, basePrice, tariff);
        if (activeLicensesCount < 1) {
            System.out.println("[WARN] Количество лицензий < 1. Установлено 1");
            this.activeLicensesCount = 1;
        } else {
            this.activeLicensesCount = activeLicensesCount;
        }
    }

    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }

    @Override
    //считывает цену биллинг
    public double calculateBillingPrice() {
        return getBasePrice() * getTariffCoefficient() * activeLicensesCount;
    }
    //промокод
    public double applyPromoCode(double discountPercent) {
        System.out.println("[WARN] Корпоративным клиентам промокоды не применяются");
        return calculateBillingPrice();
    }
    //добавляет инструктора
    public double hireInstructor(Instructor instructor) {
        setAppliedOption(instructor);
        return calculateBillingPrice() + instructor.getCost();
    }
    //доб инс. с часами
    public double hireInstructor(Instructor instructor, int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть больше 0");
        }
        setAppliedOption(instructor);
        return calculateBillingPrice() + instructor.getCost() * hours;
    }
}