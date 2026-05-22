//lex_auth_0130008620764692481835
//do not modify the above line

package integratedassignment1;

abstract public class Employee {
	//Implement your code here
	private String employeeId;
	private String employeeName;
	private double salary;
	private static int contractIdCounter;
	private static int permenantIdCounter;
	static {
		contractIdCounter = 10000;
		permenantIdCounter = 10000;
	}
	
	public Employee(String employeeName) {
		setEmployeeName(employeeName);
		if(this instanceof PermanentEmployee) {
			employeeId = "E" + ++permenantIdCounter;
		}
		else {
			employeeId = "C" + ++contractIdCounter;
		}
	}
	
	abstract public void calculateSalary(float salaryFactor);
	
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		String regex = "([A-Z][a-zA-Z]+)( {1}[A-Z][a-zA-Z]+){1,}";
		if(employeeName.matches(regex)) this.employeeName = employeeName;
	}
	
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		if(salary>0) this.salary = salary;
		else this.salary = 0;
	}
	
	public static int getContractIdCounter() {
		return contractIdCounter;
	}
	public static void setContractIdCounter(int contractIdCounter) {
		Employee.contractIdCounter = contractIdCounter;
	}
	
	public static int getPermenantIdCounter() {
		return permenantIdCounter;
	}
	public static void setPermenantIdCounter(int permenantIdCounter) {
		Employee.permenantIdCounter = permenantIdCounter;
	}
	
	//Do not modify the code given below
	@Override
	public String toString() {
		return "Employee Id: "+getEmployeeId()+", Employee Name: "+getEmployeeName();
	}
}