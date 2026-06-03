package insertdata;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JdbcConnectionDemo {
	public static void main(String[]args) {
		try {
			Class.forName("org.postgresql.Driver");//load driver
			String url="jdbc:postgresql://localhost:5432/postgres?user=postgres&password=root";//establish connection
			Connection c=DriverManager.getConnection(url);//connection created
			String sql="insert into stdinfo values(2,'Abdul Rahman',false,'2005-10-29')";//prepare sql statement
			Statement statement=c.createStatement();
			int res=statement.executeUpdate(sql);
			c.close();
			statement.close();
			System.out.println("saved");
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
     
}
