package dtisoy.hotelmanager;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

/**
 *
 * @author dtisoy
 */
public class Hotel {

    public static Vector<Room> roomList;

    public Hotel() {
        this.roomList = new Vector<Room>();

        Room room1 = new Room(1, true, 120000);
        Room room2 = new Room(2, true, 120000);
        Room room3 = new Room(3, true, 120000);
        Room room4 = new Room(4, true, 120000);
        Room room5 = new Room(5, true, 120000);
        Room room6 = new Room(6, true, 120000);
        Room room7 = new Room(7, true, 120000);
        Room room8 = new Room(8, true, 120000);
        Room room9 = new Room(9, true, 120000);
        Room room10 = new Room(10, true, 120000);

        this.roomList.add(room1);
        this.roomList.add(room2);
        this.roomList.add(room3);
        this.roomList.add(room4);
        this.roomList.add(room5);
        this.roomList.add(room6);
        this.roomList.add(room7);
        this.roomList.add(room8);
        this.roomList.add(room9);
        this.roomList.add(room10);
    }

    public String searchRoomEntryDate(int number) {
        for (Room room : roomList) {
            if (number == room.getRoomNumber()) {
                Date date = room.getGuest().getCheckInDate();
                DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
                return dateFormat.format(date);
            }

        }
        return "";
    }

    public boolean searchOccupiedRoom(int number) {
        for (Room room : roomList) {
            if (number == room.getRoomNumber() && !room.isAvailable()) {
                return true;
            }
        }
        return false;
    }
}
