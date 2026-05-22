//lex_auth_0130008620764692481835
//do not modify the above line

package integratedassignment1;

public class PermanentEmployee extends Employee{
	//Implement your code here
	private double basicPay;
	private String[] salaryComponents;
	private float experience;
	private Asset[] assets;
	
	public PermanentEmployee(String employeeName, double basicPay, String[] salaryComponents, Asset[] assets) {
		super(employeeName);
		this.basicPay = basicPay;
		this.salaryComponents = salaryComponents;
		this.assets = assets;
	}
	
	public double calculateBonus(float experience) throws InvalidExperienceException{
		if(experience>=2.5f && experience<4.0f) return 2550;
		else if(experience>=4.0f && experience<8.0f) return 5000;
		else if(experience>=8.0f && experience<12.0f) return 8750;
		else if(experience>=12.0f) return 13000;
		else throw new InvalidExperienceException("A minimum of 2.5 years is required for bonus");
	}
	
	public void calculateSalary(float experience) {
		this.experience = experience;
		//bonus calculartion:
		double bonus = 0;
		try {
			bonus = calculateBonus(experience);
		}
		catch(InvalidExperienceException e) {
			bonus = 0;
		}
		finally {
			//DA and HRA calculation:
			double DA = 0, HRA = 0;
			for(int i=0;i<2;i++) {
				if(salaryComponents[i].charAt(0) == 'D') {
					DA = Double.parseDouble(salaryComponents[i].substring(salaryComponents[i].length()-2, salaryComponents[i].length()));
				}
				else {
					HRA = Double.parseDouble(salaryComponents[i].substring(salaryComponents[i].length()-2, salaryComponents[i].length()));
				}
			}
			double da = basicPay*(DA/100.0);
			double hra = basicPay*(HRA/100.0);
			setSalary(Math.round(basicPay+bonus+da+hra));
		}
	}
	
	public Asset[] getAssetsByDate(String lastDate) throws InvalidAssetsException {
		Asset[] finalAssets = new Asset[assets.length];
		int index = 0;
		Resources r = new Resources();
		int yearL = Integer.parseInt(lastDate.substring(0,4));
		String month = lastDate.substring(5,8);
		int monthL = r.getMonth(month);
		int dateL = Integer.parseInt(lastDate.substring(9,11));
		
		for(int i=0;i<assets.length;i++) {
			String expiry = assets[i].getAssetExpiry();
			int yearC = Integer.parseInt(expiry.substring(0,4));
			month = expiry.substring(5,8);
			int monthC = r.getMonth(month);
			int dateC = Integer.parseInt(expiry.substring(9,11));
			
			if(yearC<yearL) {
				finalAssets[index] = assets[i];
				index++;
			}
			else if(yearC==yearL){
			    if(monthC<monthL) {
			    	finalAssets[index] = assets[i];
			    	index++;
			    }
			    else if(monthC==monthL){
			        if(dateC<=dateL) {
			        	finalAssets[index] = assets[i];
			        	index++;
			        }
			    }
			}
		}
		int i=0;
		for(;i<finalAssets.length;i++) {
			if(finalAssets[i] != null) break;
		}
		if(i==finalAssets.length) throw  new InvalidAssetsException("No assets found for the given criteria!");
		return finalAssets;
	}
	
	public double getBasicPay() {
		return basicPay;
	}
	public void setBasicPay(double basicPay) {
		this.basicPay = basicPay;
	}
	
	public String[] getSalaryComponents() {
		return salaryComponents;
	}
	public void setSalaryComponents(String[] salaryComponents) {
		this.salaryComponents = salaryComponents;
	}
	
	public float getExperience() {
		return experience;
	}
	public void setExperience(float experience) {
		this.experience = experience;
	}
	
	public Asset[] getAssets() {
		return assets;
	}
	public void setAssets(Asset[] assets) {
		this.assets = assets;
	}
	
	//Do not modify the code given below
	@Override
	public String toString() {
		return "Employee Id: "+getEmployeeId()+", Employee Name: "+getEmployeeName()+", Basic Pay: "+getBasicPay()+", Salary Components: "+getSalaryComponents()+", Assets: "+getAssets();
	}
}