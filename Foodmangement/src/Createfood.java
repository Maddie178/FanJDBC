import java.sql.*;
public class Createfood {
    public static void cfood() throws Exception {
    	String url = "jdbc:mysql://127.0.0.1:3306/foodmanagement";
    	String username ="root";
    	String password ="madhan178";
    	String query ="insert into items value (?,?,?) ";
    	Connection con =DriverManager.getConnection(url, username, password);
    	PreparedStatement ps = con.prepareStatement(query);
    	ps.setInt(1,12);
    	ps.setString(2,"Briyani");
    	ps.setInt(3, 400);
    	ps.executeUpdate();
    	con.close();
    	
    }

	public static void main(String[] args) throws Exception{
		cfood();
	}
}

