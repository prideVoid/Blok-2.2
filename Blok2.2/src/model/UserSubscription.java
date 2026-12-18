package model;

public class UserSubscription extends SkiPass {
    //передаёт на skipass
    public UserSubscription(String name, double basePrice, String tariff) {
        super(name, basePrice, tariff);
    }

    public UserSubscription(String name, double basePrice) {
        super(name, basePrice, "1day");
    }

    @Override
    //считает цену
    public double calculateBillingPrice() {
        return getBasePrice() * getTariffCoefficient();
    }
    //доб. инс.
    public double hireInstructor(Instructor instructor) {
        setAppliedOption(instructor);
        return calculateBillingPrice() + instructor.getCost();
    }
    //доб. инс. с часами
    public double hireInstructor(Instructor instructor, int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть больше 0");
        }
        setAppliedOption(instructor);
        return calculateBillingPrice() + instructor.getCost() * hours;
    }
}