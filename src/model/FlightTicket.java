package model;

abstract public class FlightTicket {
    private final String ownerName;
    private final double baseTicketPrice;
    private final String planName;

    //private Baggage registerBaggage = null;

    /*public FlightTicket(String ownerName, double baseTicketPrice) {
        this(ownerName, baseTicketPrice, "ECONOMY");
    }*/

    public FlightTicket(String ownerName, double baseTicketPrice, String planName) {
        this.ownerName = ownerName;
        this.baseTicketPrice = baseTicketPrice;
        this.planName = planName.toUpperCase();
    }

    public abstract double calculateFinalPrice();
    /*{ final double planModifier = switch(planName) {
            case "ECONOMY" -> 1;
            case "COMFORT" -> 1.5;
            case "BUSINESS" -> 3;
            default -> {
                System.out.println("[Система] Неизвестный тариф. Применен коэффициент тарифа 'ЭКОНОМ'.");
                yield 1;
            }
        };

        double finalPrice = baseTicketPrice * planModifier;
        return finalPrice;
    }*/

    /*public double calculateFinalPrice(Baggage baggage) {
        this.registerBaggage = baggage;

        double finalPrice = calculateFinalPrice() + baggage.getRegisterBasePrice();
        return finalPrice;
    }*/

   /* public double calculateFinalPrice(Baggage baggage, double weight) {
        this.registerBaggage = baggage;

        double finalPrice = (calculateFinalPrice() + baggage.getRegisterBasePrice()) * baggage.getRegisterBaggageModifier();
        return finalPrice;
    }*/

    public String getOwnerName() { return ownerName; }

    public double getBaseTicketPrice() { return baseTicketPrice; }

    public String getPlanName() { return  planName; }

    //public Baggage getRegisterBaggage() { return registerBaggage; }
}
