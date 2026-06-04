package createstmt_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateStatement {
         public static void main(String[]args) {
        	 try {
				Class.forName("org.postgresql.Driver");
				 String url="jdbc:postgresql://localhost:5432/postgres?user=postgres&password=root";
	        	 
	        	 Connection c=DriverManager.getConnection(url);
	        	 String sql="create table student (regno integer primary key,name character varying ,mobileno bigint)";
	        	 Statement s=c.createStatement();
	        	 s.execute(sql);
	        	 System.out.println("table created");
	        	 c.close();
	        	 
	        	
			 } catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
        	
         }
         
}
