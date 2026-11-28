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
class CheckOutWindow extends JFrame implements ActionListener {

    private Container container;
    private JLabel lRoom, lCheckinDate, lCheckoutDate, ldaysnumber, lTotalPayment;
    private JTextField fCheckoutDate;
    private JButton btnCalculate, btnRecordCheckout;
    private Hotel hotel;
    private int roomNumber, roomPosition;
    private Room occupedRoom;

    public CheckOutWindow(Hotel hotel, int roomNumber) {
        this.hotel = hotel;
        this.roomNumber = roomNumber;
        this.start();
        this.setTitle("Guest Check Out");
        this.setSize(260, 260);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    private void start() {
        this.container = this.getContentPane();
        this.container.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(3, 3, 3, 3);

        this.lRoom = new JLabel();
        this.configLabelWidget(this.lRoom, "Room: " + this.roomNumber, 0, c);

        String date = this.hotel.searchRoomEntryDate(this.roomNumber);
        this.lCheckinDate = new JLabel();
        this.configLabelWidget(this.lCheckinDate, "Check in Date: " + date, 1, c);

        this.lCheckoutDate = new JLabel();
        this.configLabelWidget(this.lCheckoutDate, "Check out date (yyyy-mm-dd): ", 2, c);

        this.fCheckoutDate = new JTextField();
        this.configTextFieldWidget(this.fCheckoutDate, 3, c);

        this.btnCalculate = new JButton("Calculate");
        c.gridx = 0;
        c.gridy = 4;
        this.container.add(this.btnCalculate, c);
        this.btnCalculate.addActionListener(this);

        this.ldaysnumber = new JLabel();
        this.configLabelWidget(this.ldaysnumber, "Days amount", 5, c);

        this.lTotalPayment = new JLabel();
        this.configLabelWidget(this.lTotalPayment, "Total: $", 6, c);

        this.btnRecordCheckout = new JButton("record Checkout");
        c.gridx = 0;
        c.gridy = 7;
        this.container.add(this.btnRecordCheckout, c);
        this.btnRecordCheckout.setEnabled(false);
        this.btnRecordCheckout.addActionListener(this);
    }

    private void configLabelWidget(JLabel label, String labeltext, int gridy, GridBagConstraints c) {
        label.setText(labeltext);
        c.gridx = 0;
        c.gridy = gridy;
        this.container.add(label, c);
    }

    private void configTextFieldWidget(JTextField field, int gridy, GridBagConstraints c) {
        c.gridx = 0;
        c.gridy = gridy;
        this.container.add(field, c);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.btnCalculate) {
            String outDate = this.fCheckoutDate.getText();

            String inDate = this.hotel.searchRoomEntryDate(this.roomNumber);

            for (int i = 0; i < this.hotel.roomList.size(); i++) {

                this.occupedRoom = (Room) hotel.roomList.elementAt(i);

                if (this.occupedRoom.getRoomNumber() == this.roomNumber) {
                    try {
                        this.roomPosition = i;
                        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                        Date parseOutDate = dateFormat.parse(outDate);
                        this.occupedRoom.getGuest().setCheckOutDate(parseOutDate);
                        Date parseInDate = this.occupedRoom.getGuest().getCheckInDate();

                        if (parseInDate.compareTo(parseOutDate) < 0) {
                            int amount = this.occupedRoom.getGuest().getStayDays();
                            this.ldaysnumber.setText("Amount of days" + amount);

                            double price = amount * this.occupedRoom.getDayPrice();
                            this.lTotalPayment.setText("Total: $%.2f".formatted(price));
                            this.btnRecordCheckout.setEnabled(true);
                        } else {
                            JOptionPane.showMessageDialog(this,
                                    "Check out date is less than Check in date", "Message",
                                    JOptionPane.ERROR_MESSAGE, null);

                        }
                    } catch (ParseException err) {
                        JOptionPane.showMessageDialog(this,
                                "the date is not in the right format",
                                "Message", JOptionPane.ERROR_MESSAGE, null);
                    }
                }
            }
        }
        if (e.getSource() == this.btnRecordCheckout) {
            this.occupedRoom.setGuest(null);
            this.occupedRoom.setAvailable(true);
            this.hotel.roomList.set(this.roomPosition, this.occupedRoom);

            JOptionPane.showMessageDialog(this,
                    "Guest Checkout has been registered",
                    "Message", JOptionPane.INFORMATION_MESSAGE, null);
            this.setVisible(false);

        }
    }

}
