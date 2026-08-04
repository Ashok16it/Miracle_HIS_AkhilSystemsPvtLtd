package dataBase;
	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;

	public class DBUtils {

	    public static String getEmployeeName(int employeeId) throws Exception {

	        Connection con = DBConnection.getConnection();

	        String query = "SELECT EmployeeName FROM Employee WHERE EmployeeId = ?";

	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, employeeId);

	        ResultSet rs = ps.executeQuery();

	        String employeeName = null;

	        if (rs.next()) {
	            employeeName = rs.getString("EmployeeName");
	        }

	        rs.close();
	        ps.close();
	        con.close();

	        return employeeName;
	    }
}

	

