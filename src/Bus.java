public class Bus {
    
    private  int busId;
    private String source;
    private String destination;
    private int totalSeats;
    private int availableSeats;

    Bus(int busId, String source,String destination,int totalSeats){
        this.busId=busId;
        this.source=source;
        this.destination=destination;
        this.totalSeats=totalSeats;
        this.availableSeats=totalSeats;
    }

    public int getBusId() {
        return busId;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getTotalSeats() {
        return totalSeats;
    }
    public boolean bookSeat(int seats) {
        if (availableSeats >= seats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }

    public void displayInfo() {
        System.out.println("Bus ID: " + busId + ", From: " + source + " To: " + destination + ", Seats Left: " + availableSeats);
    }

    
}
