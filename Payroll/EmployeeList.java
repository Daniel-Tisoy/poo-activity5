package dtisoy.payroll;

import java.util.Vector;

/**
 *
 * @author dtisoy
 */
public class EmployeeList {

    public Vector<Employee> list;
    public double totalPayroll = 0;

    public EmployeeList() {
        list = new Vector<>();
    }

    public void addEmployee(Employee e) {
        list.add(e);
    }

    public double calculateTotalPayroll() {
        for (int i = 0; i < list.size(); i++) {
            Employee e = (Employee) list.elementAt(i);
            totalPayroll = totalPayroll + e.calculatePayroll();
        }
        return totalPayroll;
    }

    public String[][] getMatrix() {
        String data[][] = new String[list.size()][3];
        for (int i = 0; i < list.size(); i++) {
            Employee e = (Employee) list.elementAt(i);
            data[i][0] = e.getName();
            data[i][1] = e.getLastname();
            data[i][2] = Double.toString(e.calculatePayroll());

            totalPayroll = totalPayroll + e.calculatePayroll();
        }
        return data;
    }

    public String convertText() {
        String text = "";
        for (Employee e : list) {
            String formatEmployeeData = "Name: %s\nLastname: %s\nRole: %s\nGender: %s\nSalary: %.2f\nDays worked: %d\nOther income: %.2f\nHealth care payments: %.2f\nPension Contributions: %.2f".formatted(e.getName(), e.getLastname(),
                    e.getRole(),
                    e.getGender(),
                    e.getDaily_wage(),
                    e.getDays_worked(),
                    e.getOtherIncome(),
                    e.getHealth_payments(),
                    e.getPension_contrib());
            String separator = "\n-----------------\n";
            text = text + formatEmployeeData + separator;
        }
        text = text + "Total Payroll: $%.2f".formatted(this.calculateTotalPayroll());
        return text;
    }
}
