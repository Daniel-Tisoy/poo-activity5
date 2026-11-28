package dtisoy.payroll;

import java.awt.Container;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;

/**
 *
 * @author dtisoy
 */
public final class MainWindow extends JFrame implements ActionListener {

    private Container container;
    public EmployeeList employees;
    private JMenuBar menuBar;
    private JMenu menuOptions;
    private JMenuItem itemMenu1, itemMenu2, itemMenu3;

    public MainWindow() {
        this.employees = new EmployeeList();
        this.start();
        this.setTitle("Payroll");
        this.setSize(280, 380);
        this.setLocationRelativeTo(null); // center of the screen
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
    }

    public void start() {
        this.container = this.getContentPane();
        this.container.setLayout(null);
        this.menuBar = new JMenuBar();
        this.menuOptions = new JMenu("Menu");
        this.itemMenu1 = new JMenuItem("Add employee");
        this.itemMenu2 = new JMenuItem("Calculate payroll");
        this.itemMenu3 = new JMenuItem("Save file");

        this.menuOptions.add(this.itemMenu1);
        this.menuOptions.add(this.itemMenu2);
        this.menuOptions.add(new JSeparator());
        this.menuOptions.add(this.itemMenu3);

        this.menuBar.add(this.menuOptions);
        this.setJMenuBar(this.menuBar);

        this.itemMenu1.addActionListener(this);
        this.itemMenu2.addActionListener(this);
        this.itemMenu3.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.itemMenu1) {
            UIAddEmployee addWindow = new UIAddEmployee(this.employees);
            addWindow.setVisible(true);
        }

        if (e.getSource() == this.itemMenu2) {
            //EmployeeList empleados = this.employees;
            //System.out.println(empleados.convertText());
            UIPayroll payrollWindow = new UIPayroll(this.employees);
           
            payrollWindow.setVisible(true);
        }

        if (e.getSource() == this.itemMenu3) {
            JFileChooser fc = new JFileChooser();

            fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            int response = fc.showOpenDialog(this);

            if (response == JFileChooser.APPROVE_OPTION) {
                File selectedDir = fc.getSelectedFile();
                String name = selectedDir.getName();

                try {
                    String content = this.employees.convertText();

                    File file = new File(selectedDir, "Payroll.txt");

                    FileWriter fw = new FileWriter(file);

                    try (BufferedWriter bw = new BufferedWriter(fw)) {
                        bw.write(content);
                    }

                    String text = "The file of payroll Payroll.txt has been created in %s".formatted(name);

                    JOptionPane.showMessageDialog(this, text, "message", JOptionPane.INFORMATION_MESSAGE, null);

                } catch (HeadlessException | IOException err) {
                    err.printStackTrace();
                }
            }
        }
    }

}
