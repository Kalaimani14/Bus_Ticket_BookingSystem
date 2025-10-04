
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    
    private List<Bus> buses;
    private List <Ticket> tickets;
    
    BookingSystem() {
        buses=new ArrayList<>();
        tickets=new ArrayList<>();
        seedBuses();
    }

    private void seedBuses() {
        buses.add(new Bus(1, "Delhi", "Mumbai", 40));
        buses.add(new Bus(2, "Chennai", "Bangalore", 30));
        buses.add(new Bus(3, "Kolkata", "Patna", 35));
    }
    
    public void showAvailableBuses() {
        System.out.println("Available Buses:");
        for (Bus bus : buses) {
            bus.displayInfo();
        }
    }
    public Bus getBusById(int busId) {
        for (Bus bus : buses) {
            if (bus.getBusId() == busId) {
                return bus;
            }
        }
        return null;
    }
    public void bookTicket(String name, int age, int busId, int seats) {
        Bus bus = getBusById(busId);
        if (bus != null && bus.bookSeat(seats)) {
            Passenger passenger = new Passenger(name, age);
            Ticket ticket = new Ticket(passenger, bus, seats);
            tickets.add(ticket);
            System.out.println("Ticket booked successfully!");
            ticket.displayTicket();
        } else {
            System.out.println("Booking failed. Not enough seats or invalid bus ID.");
        }
    }
}
