package dtisoy.hotelmanager;

import java.awt.Container;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

/**
 *
 * @author dtisoy
 */
class RoomWindow extends JFrame implements ActionListener {

    private Container container;
    private JLabel lRoom1, lRoom2, lRoom3, lRoom4, lRoom5, lRoom6, lRoom7, lRoom8, lRoom9, lRoom10;
    private JLabel lAvRoom1, lAvRoom2, lAvRoom3, lAvRoom4, lAvRoom5, lAvRoom6, lAvRoom7, lAvRoom8, lAvRoom9, lAvRoom10;

    private JLabel lSelectedRoom;
    private JSpinner fSelectedRoom;
    private SpinnerNumberModel spinnerModel;
    private JButton btnAccept;
    private Hotel hotel;

    public RoomWindow(Hotel hotel) {
        this.hotel = hotel;
        this.start();
        this.setTitle("Rooms");
        this.setSize(760, 260);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

    }

    private void start() {
        this.container = this.getContentPane();
        this.container.setLayout(null);

        Room room;

        //Room 1
        Rectangle room1Bound = new Rectangle(20, 30, 130, 23);
        Rectangle avRoom1Bound = new Rectangle(20, 50, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(0);
        this.lRoom1 = new JLabel();
        this.lAvRoom1 = new JLabel();
        this.roomDefaultInfo(this.lRoom1, "Room 1", this.lAvRoom1, room1Bound, avRoom1Bound, room);
        //Room 2
        Rectangle room2Bound = new Rectangle(160, 30, 130, 23);
        Rectangle avRoom2Bound = new Rectangle(160, 50, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(1);
        this.lRoom2 = new JLabel();
        this.lAvRoom2 = new JLabel();
        this.roomDefaultInfo(this.lRoom2, "Room 2", this.lAvRoom2, room2Bound, avRoom2Bound, room);
        //Room 3
        Rectangle room3Bound = new Rectangle(300, 30, 130, 23);
        Rectangle avRoom3Bound = new Rectangle(300, 50, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(2);
        this.lRoom3 = new JLabel();
        this.lAvRoom3 = new JLabel();
        this.roomDefaultInfo(this.lRoom3, "Room 3", this.lAvRoom3, room3Bound, avRoom3Bound, room);
            //Room 4
        Rectangle room4Bound = new Rectangle(440, 30, 130, 23);
        Rectangle avRoom4Bound = new Rectangle(440, 50, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(3);
        this.lRoom4 = new JLabel();
        this.lAvRoom4 = new JLabel();
        this.roomDefaultInfo(this.lRoom4, "Room 4", this.lAvRoom4, room4Bound, avRoom4Bound, room);
        //Room 5
        Rectangle room5Bound = new Rectangle(580, 30, 130, 23);
        Rectangle avRoom5Bound = new Rectangle(580, 50, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(4);
        this.lRoom5 = new JLabel();
        this.lAvRoom5 = new JLabel();
        this.roomDefaultInfo(this.lRoom5, "Room 5", this.lAvRoom5, room5Bound, avRoom5Bound, room);
        //Room 6
        Rectangle room6Bound = new Rectangle(20, 120, 130, 23);
        Rectangle avRoom6Bound = new Rectangle(20, 140, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(5);
        this.lRoom6 = new JLabel();
        this.lAvRoom6 = new JLabel();
        this.roomDefaultInfo(this.lRoom6, "Room 6", this.lAvRoom6, room6Bound, avRoom6Bound, room);
        //Room 7
        Rectangle room7Bound = new Rectangle(160, 120, 130, 23);
        Rectangle avRoom7Bound = new Rectangle(160, 140, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(6);
        this.lRoom7 = new JLabel();
        this.lAvRoom7 = new JLabel();
        this.roomDefaultInfo(this.lRoom7, "Room 7", this.lAvRoom7, room7Bound, avRoom7Bound, room);
        //Room 8
        Rectangle room8Bound = new Rectangle(300, 120, 130, 23);
        Rectangle avRoom8Bound = new Rectangle(300, 140, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(7);
        this.lRoom8 = new JLabel();
        this.lAvRoom8 = new JLabel();
        this.roomDefaultInfo(this.lRoom8, "Room 8", this.lAvRoom8, room8Bound, avRoom8Bound, room);
        //Room 9
        Rectangle room9Bound = new Rectangle(440, 120, 130, 23);
        Rectangle avRoom9Bound = new Rectangle(440, 140, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(8);
        this.lRoom9 = new JLabel();
        this.lAvRoom9 = new JLabel();
        this.roomDefaultInfo(this.lRoom9, "Room 9", this.lAvRoom9, room9Bound, avRoom9Bound, room);
        //Room 10
        Rectangle room10Bound = new Rectangle(580, 120, 130, 23);
        Rectangle avRoom10Bound = new Rectangle(580, 140, 100, 23);
        room = (Room) this.hotel.roomList.elementAt(9);
        this.lRoom10 = new JLabel();
        this.lAvRoom10 = new JLabel();
        this.roomDefaultInfo(this.lRoom10, "Room 10", this.lAvRoom10, room10Bound, avRoom10Bound, room);

        this.lSelectedRoom = new JLabel();
        this.lSelectedRoom.setText("room for reservation");
        this.lSelectedRoom.setBounds(250, 180, 135, 23);
        this.fSelectedRoom = new JSpinner();
        this.spinnerModel = new SpinnerNumberModel();
        this.spinnerModel.setMaximum(10);
        this.spinnerModel.setMinimum(1);
        this.spinnerModel.setValue(1);

        this.fSelectedRoom.setModel(this.spinnerModel);
        this.fSelectedRoom.setBounds(380, 180, 40, 23);

        this.btnAccept = new JButton("Accept");
        this.btnAccept.setBounds(500, 180, 100, 23);

        this.container.add(this.lRoom1);
        this.container.add(this.lAvRoom1);
        this.container.add(this.lRoom2);
        this.container.add(this.lAvRoom2);
        this.container.add(this.lRoom3);
        this.container.add(this.lAvRoom3);
        this.container.add(this.lRoom4);
        this.container.add(this.lAvRoom4);
        this.container.add(this.lRoom5);
        this.container.add(this.lAvRoom5);
        this.container.add(this.lRoom6);
        this.container.add(this.lAvRoom6);
        this.container.add(this.lRoom7);
        this.container.add(this.lAvRoom7);
        this.container.add(this.lRoom8);
        this.container.add(this.lAvRoom8);
        this.container.add(this.lRoom9);
        this.container.add(this.lAvRoom9);
        this.container.add(this.lRoom10);
        this.container.add(this.lAvRoom10);
        this.container.add(this.lSelectedRoom);
        this.container.add(this.fSelectedRoom);
        this.container.add(this.btnAccept);

        this.btnAccept.addActionListener(this);
    }

    private void roomDefaultInfo(JLabel lroom, String roomTitle, JLabel lAvRoom,
            Rectangle lroomBound, Rectangle lAvRoomBound, Room room) {
        lroom.setText(roomTitle);
        lroom.setBounds(lroomBound);

        lAvRoom.setText("Available");
        lAvRoom.setBounds(lAvRoomBound);

        if (!room.isAvailable()) {
            lAvRoom.setText("Not available");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == this.btnAccept) {
            int room = (int) this.fSelectedRoom.getValue();
            if (!this.hotel.searchOccupiedRoom(room)) {
                CheckInWindow checkinWindow = new CheckInWindow(this.hotel, room);
                this.setVisible(false);
                checkinWindow.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this,
                        "The room is occuped", "Message",
                        JOptionPane.INFORMATION_MESSAGE, null);
            }
        }
    }

}
