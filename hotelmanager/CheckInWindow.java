package dtisoy.hotelmanager;

import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author dtisoy
 */
class CheckInWindow extends JFrame implements ActionListener {

    private Container container;
    private JLabel lRoom, lName, lLastname, lId, lGuest, lCheckinDate;
    private JButton btnAccept, btnCancel;
    private JTextField fName, fLastname, fId, fCheckinDate;
    private final int ReservedRoomNumber;
    private final Hotel hotel;
    private Date startDate;
    private Room reservedRoom;

    public CheckInWindow(Hotel hotel, int ReservedRoomNumber) {
        this.ReservedRoomNumber = ReservedRoomNumber;
        this.hotel = hotel;
        this.start();
        this.setTitle("Check In");
        this.setSize(290, 250);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    private void start() {
        this.container = this.getContentPane();
        this.container.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(3, 3, 3, 3);
        // label room - checkin
        this.lRoom = new JLabel();
        this.configLabelWidget(this.lRoom, "Room: " + this.ReservedRoomNumber, 0, c);

        this.lCheckinDate = new JLabel();
        this.configLabelWidget(this.lCheckinDate, "Date (yyyy-mm-dd): ", 1, c);
        this.fCheckinDate = new JTextField();
        this.configTextFieldWidget(this.fCheckinDate, "", 1, c);

        this.lGuest = new JLabel();
        this.configLabelWidget(this.lGuest, "Guest", 2, c);

        this.lName = new JLabel();
        this.configLabelWidget(this.lName, "Name", 3, c);
        this.fName = new JTextField();
        this.configTextFieldWidget(this.fName, "", 3, c);

        this.lLastname = new JLabel();
        this.configLabelWidget(this.lLastname, "Lastname", 4, c);
        this.fLastname = new JTextField();
        this.configTextFieldWidget(this.fLastname, "", 4, c);

        this.lId = new JLabel();
        this.configLabelWidget(this.lId, "ID", 5, c);
        this.fId = new JTextField();
        this.configTextFieldWidget(this.fId, "", 5, c);
        this.btnAccept = new JButton("Accept");
        c.gridx = 0;
        c.gridy = 6;
        this.container.add(this.btnAccept, c);
        this.btnAccept.addActionListener(this);

        this.btnCancel = new JButton("Cancel");
        c.gridx = 1;
        c.gridy = 6;
        this.container.add(this.btnCancel, c);
        this.btnCancel.addActionListener(this);

    }

    private void configLabelWidget(JLabel label, String labeltext, int gridy, GridBagConstraints c) {
        label.setText(labeltext);
        c.gridx = 0;
        c.gridy = gridy;
        this.container.add(label, c);
    }

    private void configTextFieldWidget(JTextField field, String text, int gridy, GridBagConstraints c) {
        field.setText(text);
        c.gridx = 1;
        c.gridy = gridy;
        this.container.add(field, c);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.btnAccept) {
            int position = -1;
            for (Room room : this.hotel.roomList) {
                if (room.getRoomNumber() == this.ReservedRoomNumber) {
                    try {
                        position = room.getRoomNumber() - 1;
                        String enteredDate = this.fCheckinDate.getText();
                        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                        Date date = dateFormat.parse(enteredDate);

                        Guest guest = new Guest(this.fName.getText(), this.fLastname.getText(), Integer.parseInt(this.fId.getText()));
                        guest.setCheckInDate(date);
                        room.setGuest(guest);
                        room.setAvailable(false);
                        this.reservedRoom = room;
                        this.hotel.roomList.set(position, room);

                        JOptionPane.showMessageDialog(this, "The guest has been registered", "message", JOptionPane.INFORMATION_MESSAGE, null);
                        this.setVisible(false);
                        break;
                    } catch (ParseException err) {
                        JOptionPane.showMessageDialog(this, "null field or bad number format", "error", JOptionPane.ERROR_MESSAGE, null);

                    }
                }
            }
        }
        if (e.getSource() == this.btnCancel) {
            this.setVisible(false);
        }
    }

}
