//lex_auth_0130008620764692481835
//do not modify the above line

package integratedassignment1;

public class Resources {
	//Implement your code here
	public static int getMonth(String month) {
		String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
		int i=0;
		for(;i<months.length;i++) {
			if(month.equals(months[i])) break;
		}
		if(i == months.length)return 0;
		return i+1;
	}
}