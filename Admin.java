//lex_auth_0130008620764692481835
//do not modify the above line

package integratedassignment1;

public class Admin {
	//Implement your code here
	public void generateSalarySlip(Employee[] employees, float[] salaryFactor){
		for(int i=0;i<employees.length;i++) {
				employees[i].calculateSalary(salaryFactor[i]);
		}
	}
	
	public int generateAssetsReport(Employee[] employees, String lastDate) {
		int count = 0;
		for(int i=0;i<employees.length;i++) {
			Asset[] assets = null;
			if(employees[i] instanceof PermanentEmployee) {
				PermanentEmployee p = (PermanentEmployee)employees[i];
				try {
					assets = p.getAssetsByDate(lastDate);
				}
				catch(InvalidAssetsException e) {
					count = -1;
				}
				finally {
					if(count == -1) return count;
					for(int j=0;j<assets.length;j++) {
						if(assets[j] != null) count++;
					}
				}
			}
		}
		return count;
	}
	
	public String[] generateAssetsReport(Employee[] employees, char assetCategory) {
		String[] assetIds = new String[3*employees.length];
		int index = 0;
		for(int i=0;i<employees.length;i++) {
			if(employees[i] instanceof PermanentEmployee) {
				PermanentEmployee p = (PermanentEmployee)employees[i];
				for(int j=0;j<p.getAssets().length;j++) {
					String ch = ""+p.getAssets()[j].getAssetId().charAt(0);
					String aC = ""+assetCategory;
					if(ch.equalsIgnoreCase(aC) ) {
						assetIds[index] = p.getAssets()[j].getAssetId();
						index++;
					}
				}
			}
		}
		return assetIds;
	}
}