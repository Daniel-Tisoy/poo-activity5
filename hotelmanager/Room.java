package dtisoy.hotelmanager;

/**
 *
 * @author dtisoy
 */
class Room {

    private int roomNumber;
    private boolean available;
    private double dayPrice;
    private Guest guest;

    public Room(int roomNumber, boolean available, double dayPrice) {
        this.roomNumber = roomNumber;
        this.available = available;
        this.dayPrice = dayPrice;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getDayPrice() {
        return dayPrice;
    }

    public Guest getGuest() {
        return guest;
    }

    public boolean isAvailable() {
        return this.available;
    }

}
