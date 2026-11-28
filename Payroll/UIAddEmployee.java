package dtisoy.payroll;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

/**
 *
 * @author dtisoy
 */
public class UIAddEmployee extends JFrame implements ActionListener {

    private Container container;
    private EmployeeList list;
    private JLabel lName, lLastname, lRole, lDailyWage, lNumberDays, lGender, lOtherIncome, lHealthPayments, lPension;
    private JTextField fName, fLastname, fDailyWage, fOtherIncome, fHealthPayments, fPension;
    private ButtonGroup groupGender;
    private JRadioButton male, female;
    private JComboBox fRole;
    private JSpinner fNumberDays;
    private SpinnerNumberModel spinnerModel;
    private JButton btnAdd, btnClean;

    public UIAddEmployee(EmployeeList emplList) {
        
        this.list = emplList;
        this.start();
        this.setTitle("Add Employee");
        this.setSize(300, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    private void start() {
        this.container = this.getContentPane();
        this.container.setLayout(null);
        // name
        this.lName = new JLabel();
        this.lName.setText("Name");
        this.lName.setBounds(20, 20, 135, 23);
        this.fName = new JTextField();
        this.fName.setBounds(160, 20, 100, 23);
        // lastname
        this.lLastname = new JLabel();
        this.lLastname.setText("Lastname");
        this.lLastname.setBounds(20, 50, 135, 23);
        this.fLastname = new JTextField();
        this.fLastname.setBounds(160, 50, 100, 23);
        // role
        this.lRole = new JLabel();
        this.lRole.setText("Role");
        this.lRole.setBounds(20, 80, 135, 23);
        this.fRole = new JComboBox();
        this.fRole.addItem("Executive");
        this.fRole.addItem("Strategic");
        this.fRole.addItem("Operational");
        this.fRole.setBounds(160, 80, 100, 23);
        // Gender
        this.lGender = new JLabel();
        this.lGender.setText("Gender");
        this.lGender.setBounds(20, 110, 100, 30);
        this.groupGender = new ButtonGroup();
        this.male = new JRadioButton("Male", true);
        this.male.setBounds(160, 110, 100, 30);
        this.groupGender.add(this.male);
        this.female = new JRadioButton("Female");
        this.female.setBounds(160, 140, 100, 30);        
        this.groupGender.add(this.female);
        //daily wage
        this.lDailyWage = new JLabel();
        this.lDailyWage.setText("Daily Wage");
        this.lDailyWage.setBounds(20, 170, 130, 23);
        this.fDailyWage = new JTextField();
        this.fDailyWage.setBounds(160, 170, 100, 23);
        // worked days
        this.lNumberDays = new JLabel();
        this.lNumberDays.setText("Worked days in month");
        this.lNumberDays.setBounds(20, 200, 135, 23);
        this.fNumberDays = new JSpinner();
        this.spinnerModel = new SpinnerNumberModel();
        this.spinnerModel.setMinimum(1);
        this.spinnerModel.setMaximum(31);
        this.spinnerModel.setValue(30);
        this.fNumberDays.setBounds(160, 200, 40, 23);
        //Other Income
        this.lOtherIncome = new JLabel();
        this.lOtherIncome.setText("Other Income:");
        this.lOtherIncome.setBounds(20, 230, 135, 23);
        this.fOtherIncome = new JTextField();
        this.fOtherIncome.setBounds(160, 230, 100, 23);
        // health contributions
        this.lHealthPayments = new JLabel();
        this.lHealthPayments.setText("Health contributions:");
        this.lHealthPayments.setBounds(20, 260, 135, 23);
        this.fHealthPayments = new JTextField();
        this.fHealthPayments.setBounds(160, 260, 100, 23);
        // pension contribution
        this.lPension = new JLabel();
        this.lPension.setText("Pension contributions:");
        this.lPension.setBounds(20, 290, 135, 23);
        this.fPension = new JTextField();
        this.fPension.setBounds(160, 290, 100, 23);

        this.btnAdd = new JButton();
        this.btnAdd.setText("Add");
        this.btnAdd.setBounds(20, 320, 100, 23);
        this.btnAdd.addActionListener(this);

        this.btnClean = new JButton();
        this.btnClean.setText("Clean");
        this.btnClean.setBounds(160, 320, 80, 23);
        this.btnClean.addActionListener(this);

        this.container.add(this.lName);
        this.container.add(this.fName);
        this.container.add(this.lLastname);
        this.container.add(this.fLastname);
        this.container.add(this.lRole);
        this.container.add(this.fRole);
        this.container.add(this.lGender);
        this.container.add(this.male);
        this.container.add(this.female);
        this.container.add(this.lDailyWage);
        this.container.add(this.fDailyWage);
        this.container.add(this.lNumberDays);
        this.container.add(this.fNumberDays);
        this.container.add(this.lOtherIncome);
        this.container.add(this.fOtherIncome);
        this.container.add(this.lHealthPayments);
        this.container.add(this.fHealthPayments);
        this.container.add(this.lPension);
        this.container.add(this.fPension);
        this.container.add(this.btnAdd);
        this.container.add(this.btnClean);

    }

    public void cleanTextFieldObjects() {
        this.fName.setText("");
        this.fLastname.setText("");
        this.fDailyWage.setText("");
        this.fOtherIncome.setText("");
        this.fHealthPayments.setText("");
        this.fPension.setText("");
        this.fNumberDays.setValue(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.btnAdd) {
            this.addEmployee();
            //this.cleanTextFieldObjects();
        }
        if (e.getSource() == this.btnClean) {
            this.cleanTextFieldObjects();
        }
    }

    private void addEmployee() {
        // get role
        RoleType RType;
        String selectedItem = (String) this.fRole.getSelectedItem();

        if (selectedItem == "Executive") {
            RType = RoleType.EXECUTIVE;

        } else if (selectedItem == "Strategic") {
            RType = RoleType.STRATEGIC;

        } else {
            RType = RoleType.OPERATIONAL;
        }
        // get gender
        GenderType GType;
        if (this.male.isSelected()) {
            GType = GenderType.MALE;
        } else {
            GType = GenderType.FEMALE;
        }
        // get info form textfield
        try {
            String gname = this.fName.getText();
            String glastname = this.fLastname.getText();
            double gdailywage = Double.parseDouble(this.fDailyWage.getText());
            int gnumberdays = (int) this.fNumberDays.getValue();
            double gotherincome = Double.parseDouble(this.fOtherIncome.getText());
            double ghealthpay = Double.parseDouble(this.fHealthPayments.getText());
            double gpensioncontrib = Double.parseDouble(this.fPension.getText());

            Employee e = new Employee(gname, glastname, gdailywage, gotherincome, ghealthpay, gpensioncontrib, gnumberdays, RType, GType);
            this.list.addEmployee(e);
            
            JOptionPane.showMessageDialog(this, "The Employee has been added", "Message", JOptionPane.INFORMATION_MESSAGE, null);
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Null Field or Error in the number format", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
