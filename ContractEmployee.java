//lex_auth_0130008620764692481835
//do not modify the above line

package integratedassignment1;

public class ContractEmployee extends Employee{
	//Implement your code here
	private double wagePerHour;
	
	public ContractEmployee(String employeeName, double wagePerHour) {
		super(employeeName);
		this.wagePerHour = wagePerHour;
	}
	
	public void calculateSalary(float hoursWorked) {
		double total = wagePerHour*hoursWorked;
		double deduction = 0;
		if(hoursWorked<190) {
			deduction = (wagePerHour/2)*(190-hoursWorked);
		}
		setSalary(Math.round(total-deduction));
	}
	
	public double getWagePerHour() {
		return wagePerHour;
	}
	public void setWagePerHour(double wagePerHour) {
		this.wagePerHour = wagePerHour;
	}
	
	//Do not modify the code given below
	@Override 
	public String toString() { 
	  	return "Employee Id: "+getEmployeeId()+", Employee Name: "+getEmployeeName()+", Wage Per Hour: "+getWagePerHour(); 
	}
}