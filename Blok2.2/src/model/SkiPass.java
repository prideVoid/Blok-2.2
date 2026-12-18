package model;

public abstract class SkiPass {

    private String name;
    private double basePrice;
    private final String tariff;
    private Instructor appliedOption = null;

    //принимает имю цену и проверка тарифа
    public SkiPass(String name, double basePrice, String tariff) {
        setName(name);
        setBasePrice(basePrice);
        if (tariff == null || tariff.isBlank()) {
            throw new IllegalArgumentException("Тариф не может быть пустым");
        }
        this.tariff = tariff;

    }

    //принимает имю цену и фиксированный тариф
    public SkiPass(String name, double basePrice) {
        this(name, basePrice, "1day");
    }
    //возвращает имя
    public String getName() {
        return name;
    }

    //проверки имени
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        this.name = name;
    }

    //возвр.цену
    public double getBasePrice() {
        return basePrice;
    }

    //пров. цены
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            System.out.println("[WARN] Базовая цена не может быть <= 0. Установлено 100.0");
            this.basePrice = 100.0;
        } else {
            this.basePrice = basePrice;
        }
    }

    public String getTariff() {
        return tariff;
    }

    public Instructor getAppliedOption() {
        return appliedOption;
    }

    protected void setAppliedOption(Instructor instructor) {
        this.appliedOption = instructor;
    }
     public abstract double calculateBillingPrice();

    //коэфф. тарифа
    protected double getTariffCoefficient() {
        return switch (tariff) {
            case "1day" -> 1.0;
            case "3days" -> 2.4;
            case "morning" -> 0.8;
            default -> {
                System.out.println("[WARN] Неизвестный тариф '" + tariff + "'. Коэффициент 1.0");
                yield 1.0;
            }
        };
    }
}