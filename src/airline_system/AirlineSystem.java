package airline_system;

import model.FlightTicket;
import service.NotificationService;

public class AirlineSystem {
    private static int totalTicketsCount = 0;
    private static double totalRevenue = 0;

    private static service.NotificationService notificationService;

    public AirlineSystem(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public static void ticketPurchase(FlightTicket ticket, String contact) {
        double finalPrice = ticket.calculateFinalPrice();

        totalRevenue += finalPrice;
        totalTicketsCount++;

        String message = String.format("Билет оплачен. Тариф: [%s]. Списано: %.2f руб.", ticket.getPlanName(), finalPrice);

        notificationService.sendNotification(message, contact);

        /*if (ticket.getRegisterBaggage() != null) {
            System.out.printf ("\n--- Зарегистрирован багаж. Вес: %.2f (базовая стоимость услуги: %.2f руб).",
                    ticket.getRegisterBaggage().getWeight(), ticket.getRegisterBaggage().getRegisterBasePrice());
            if (ticket.getRegisterBaggage().getRegisterBaggageModifier() == 2) {
                System.out.println("\n--- Внимание! Вес багажа превышает 23 кг. Цена билета удвоена!");
            }
        }*/
    }

    public static void printGlobalStats() {
        System.out.println("\n==================================================");
        System.out.println("          ГЛОБАЛЬНАЯ СТАТИСТИКА АЭРОПОРТА           ");
        System.out.println("====================================================");
        System.out.println("Всего куплено билетов: " + totalTicketsCount);
        System.out.println("Общая выручка: " + totalRevenue + " руб.");
        System.out.println("====================================================");
    }

    public static int getTotalTicketsCount() { return totalTicketsCount; }
    public static double getTotalRevenue() { return totalRevenue; }
}
