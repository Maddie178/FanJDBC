import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Getfood {
	
	public static void gfood () throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/foodmanagement";
		String username = "root";
		String password = "madhan178";
		String query = "select * from items where food_id = 12";
		
		Connection con = DriverManager.getConnection(url, username, password);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		
		while(rs.next()) {
			System.out.println("Food id is "+ rs.getInt(1));
			System.out.println("Food name is "+ rs.getString(2));
			System.out.println("Food price is "+ rs.getInt(3));
		}
		con.close();
	}

	public static void main(String[] args) throws Exception {
		gfood();

}

}	