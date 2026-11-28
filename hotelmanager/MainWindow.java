package dtisoy.hotelmanager;

import java.awt.Container;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

/**
 *
 * @author dtisoy
 */
public class MainWindow extends JFrame implements ActionListener {

    private Container container;
    private JMenuBar menuBar;
    private JMenu optionMenu;
    private JMenuItem itemMenu1, itemMenu2;
    private Hotel hotel;

    public MainWindow(Hotel hotel) {
        this.hotel = hotel;

        this.start();
        this.setTitle("Hotel");
        this.setSize(280, 380);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

    }

    private void start() {
        this.container = this.getContentPane();
        this.container.setLayout(null);

        this.menuBar = new JMenuBar();
        this.optionMenu = new JMenu("Menu");
        this.itemMenu1 = new JMenuItem("Consult Rooms");
        this.itemMenu2 = new JMenuItem("Guest checkout");

        this.optionMenu.add(this.itemMenu1);
        this.optionMenu.add(this.itemMenu2);

        this.menuBar.add(this.optionMenu);
        this.setJMenuBar(this.menuBar);

        this.itemMenu1.addActionListener(this);
        this.itemMenu2.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.itemMenu1) {
            RoomWindow roomWindow = new RoomWindow(this.hotel);
            roomWindow.setVisible(true);
        }
        if (e.getSource() == this.itemMenu2) {
            try {
                String roomNumber = JOptionPane.showInputDialog(null, "Enter room number",
                        "Guest Checkout", JOptionPane.QUESTION_MESSAGE);
                
                if (roomNumber == null || roomNumber.trim().isEmpty()) {
                    return;
                }
                int number = Integer.valueOf(roomNumber);

                if (number < 1 || number > 10) {
                    JOptionPane.showMessageDialog(this,
                            "The room number must be between 1 and 10",
                            "Message", JOptionPane.INFORMATION_MESSAGE,
                            null);
                } else if (this.hotel.searchOccupiedRoom(number)) {
                    CheckOutWindow checkoutWindow = new CheckOutWindow(this.hotel, number);
                    checkoutWindow.setVisible(true);

                } else {
                    JOptionPane.showMessageDialog(this,
                            "The entered room has not been occupied",
                            "Message", JOptionPane.INFORMATION_MESSAGE, null);

                }

            } catch (HeadlessException | NumberFormatException err) {
                JOptionPane.showMessageDialog(null, "Null Field or error in the number format", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

    }

}
