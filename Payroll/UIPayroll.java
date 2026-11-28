package dtisoy.payroll;

import java.awt.Container;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author dtisoy
 */
public class UIPayroll extends JFrame {

    private Container container;
    private EmployeeList list;
    private JLabel employees, payroll;
    private JTable table;

    public UIPayroll(EmployeeList emplList) {

        this.list = emplList;
        this.start();
        this.setTitle("Employee Payroll");
        this.setSize(350, 250);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    private void start() {
        this.container = this.getContentPane();
        this.container.setLayout(null);
        this.employees = new JLabel();
        this.employees.setText("Employee List");
        this.employees.setBounds(20, 10, 135, 23);

        String[][] data = this.list.getMatrix();

        String[] titles = {"NAME", "LASTNAME", "SALARY"};

        DefaultTableModel model = new DefaultTableModel(data, titles);
        this.table = new JTable(model);
        //this.table.setBounds(20, 50, 310, 100);

        JScrollPane scrollPane = new JScrollPane(this.table);
        scrollPane.setBounds(20, 50, 310, 100);

        this.payroll = new JLabel();
        this.payroll.setText("Total month payroll = $%.2f".formatted(this.list.totalPayroll));

        this.payroll.setBounds(20, 160, 250, 23);

        this.container.add(this.employees);
        this.container.add(scrollPane);
        this.container.add(this.payroll);
    }

}
