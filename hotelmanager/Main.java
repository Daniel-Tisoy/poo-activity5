
package dtisoy.hotelmanager;

/**
 *
 * @author dtisoy
 */
public class Main {

    public static void main(String[] args) {
        MainWindow myApp;
        Hotel hotel = new Hotel();
        myApp = new MainWindow(hotel);
        myApp.setVisible(true);
    }
}
