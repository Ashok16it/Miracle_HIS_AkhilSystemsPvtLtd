package dataBase;

	import java.sql.Connection;
	import java.sql.DriverManager;

	public class DBConnection {

	    private static final String URL ="10.0.8.169";

	    private static final String USERNAME = "ashok.kumar";
	    private static final String PASSWORD = "kumar@123";

	    public static Connection getConnection() throws Exception {
	    	
	        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	    }	
	
}
