public class Ticket {
    private static int ticketCounter=1000;
    private int ticketId;
    private Passenger passenger;
    private Bus bus;
    private int seatsBooked;

    Ticket(Passenger passenger , Bus bus, int seatsBooked){

        this.ticketId=ticketCounter++;
        this.passenger=passenger;
        this.bus=bus;
        this.seatsBooked=seatsBooked;

    }

    public void displayTicket(){
        System.out.println("Ticket Id : "+ ticketId);
        System.out.println("Passenger : "+ passenger.getname()  + " Age : "+passenger.getage());
        System.out.println("Bus Id : "+bus.getBusId()+ " Source : "+bus.getSource()+" to " +"Destination : "+bus.getDestination());
        System.out.println("Seats Booked : "+seatsBooked);
    }
}
