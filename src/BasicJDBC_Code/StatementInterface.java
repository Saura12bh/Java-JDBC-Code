package BasicJDBC_Code;
import java.sql.*;
public class StatementInterface {

	public static void main(String[] args)throws Exception {
		// TODO Auto-generated method stub
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest","root", "Saurabh2003");
		
		if(con!=null)
		{
			System.out.println("connection done");
			
			Statement st=con.createStatement();
			//Statement object is used to send SQL queries to the database.
			
//			executeQuery() → used for SELECT statements
//			executeUpdate() → used for INSERT, UPDATE, DELETE  select sodun sagl operation
			
			int v=st.executeUpdate("insert into emp values(1,'ram',12)");
			if(v>0)
			{
				System.out.println("done");
			}
		}
		else
		{
			System.out.println("some error occcur");
		}
	}

}
