import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Updatefood {
	
	public static void ufood () throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/foodmanagement";
		String username = "root";
		String password = "madhan178";
		String query = "update items set food_name = 'Beef Briyani' where food_id = 420";
		
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement ps = con.prepareStatement(query);
		ps.executeUpdate();
		con.close();
	}

	public static void main(String[] args) throws Exception {
		ufood();

}
}

