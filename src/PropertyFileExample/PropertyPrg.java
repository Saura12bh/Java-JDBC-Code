package PropertyFileExample;

import java.io.*;
import java.sql.*;
import java.util.Properties;

public class PropertyPrg {
	public static void main(String[] args) throws Exception {
		
		FileInputStream f=new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\JDBC\\src\\PropertyFileExample\\config.properties");
		Properties p=new Properties();
		p.load(f);
		String dr=p.getProperty("driver");
		String ur=p.getProperty("url");
		String ps=p.getProperty("pass");
		String us=p.getProperty("user");
		
//		System.out.println(us);

		Class.forName(dr);
		Connection con = DriverManager.getConnection(ur, us, ps);
		if(con!=null)
		{
			Statement st=con.createStatement();
			int v=st.executeUpdate("insert  into emp values(4,'ac',200)");
			if(v>0)
			{
				System.out.println("done");
			}
			else {
				System.out.println("not done");

			}

		}
		else {
			System.out.println("Something is wrong");

		}
	}
}
