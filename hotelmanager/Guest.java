package dtisoy.hotelmanager;

import java.util.Date;

/**
 *
 * @author dtisoy
 */
class Guest {

    private String name, lastname;
    private int identityDocument;
    private Date checkInDate, checkOutDate;

    public Guest(String name, String lastname, int identityDocument) {
        this.name = name;
        this.lastname = lastname;
        this.identityDocument = identityDocument;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public int getStayDays() {
        int days = (int) ((this.checkOutDate.getTime() - this.checkInDate.getTime()) / 86400000);
        return days;
    }

}
