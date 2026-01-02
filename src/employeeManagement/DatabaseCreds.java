package employeeManagement;

public class DatabaseCreds {
	private final static String url = "jdbc:mysql://localhost:3306/employedb";
	private final static String uname = "root";
	private final static String pass= "root123";
	public static String getUrl() {
		return url;
	}
	public static String getUname() {
		return uname;
	}
	public static String getPass() {
		return pass;
	}
	
}
