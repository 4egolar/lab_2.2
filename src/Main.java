import service.NotificationService;
import service.impl.EmailNotification;
import service.impl.SmsNotification;
import model.Baggage;
import model.FamilyFlightTicket;
import model.FlightTicket;
import model.SingleFlightTicket;
import airline_system.AirlineSystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Запуск базы данных аэропорта ---\n");

        NotificationService smsService = new SmsNotification();
        NotificationService emailService = new EmailNotification();

        AirlineSystem smsAirport = new AirlineSystem(smsService);

        // Билет для одного пассажира
        FlightTicket ticketSingle = new SingleFlightTicket("Иванов И.И.", 2000);
        smsAirport.ticketPurchase(ticketSingle, "abc79819185510");

        System.out.println();

        AirlineSystem emailAirport = new AirlineSystem(emailService);

        // Билет для семьи
        FlightTicket ticketFamily = new FamilyFlightTicket("Петров П.П.", 1000,
                "comfort", 4);
        emailAirport.ticketPurchase(ticketFamily, "petrovy@");
        System.out.println();

        AirlineSystem.printGlobalStats();
    }
}
