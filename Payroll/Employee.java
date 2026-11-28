
package dtisoy.payroll;

/**
 *
 * @author dtisoy
 */

public class Employee {
    private String name, lastname;
    private double daily_wage, otherIncome, health_payments, pension_contrib;
    private int days_worked;
    private RoleType role;
    private GenderType gender;

    public Employee(String name, String lastname, double daily_wage, double otherIncome, double health_payments, double pension_contrib, int days_worked, RoleType role, GenderType gender) {
        this.name = name;
        this.lastname = lastname;
        this.daily_wage = daily_wage;
        this.otherIncome = otherIncome;
        this.health_payments = health_payments;
        this.pension_contrib = pension_contrib;
        this.days_worked = days_worked;
        this.role = role;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getLastname() {
        return lastname;
    }

    public double getDaily_wage() {
        return daily_wage;
    }

    public double getOtherIncome() {
        return otherIncome;
    }

    public double getHealth_payments() {
        return health_payments;
    }

    public double getPension_contrib() {
        return pension_contrib;
    }

    public int getDays_worked() {
        return days_worked;
    }

    public RoleType getRole() {
        return role;
    }

    public GenderType getGender() {
        return gender;
    }
    
    public double calculatePayroll(){
        return ((this.daily_wage * this.days_worked) + this.otherIncome - this.health_payments - this.pension_contrib);
    }

}
