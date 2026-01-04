package Statement_CRUD_Operation;

import java.sql.*;
import java.util.*;

public class Insert_Data {

	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest","root","Saurabh2003");
		Scanner sc=new Scanner(System.in);
		if(con!=null)
		{
			Statement st=con.createStatement();
//			int v=st.executeUpdate("insert into emp values(1,'sai',200)");
//			if(v>0)
//			{
//				System.out.print("data insert successfully");
//			}
//			else
//			{
//				System.out.print("data not insert successfully");
//			}
			
			
			//input form user then insert
			
			System.out.println("Enter  name id sal");
			String name=sc.nextLine();
			int id=sc.nextInt();
			int sal=sc.nextInt();
			
			int v=st.executeUpdate("insert into emp values("+id+",'"+name+"',"+sal+")");
					
					if(v>0)
					{
							System.out.print("data insert successfully");
						}
						else
						{
							System.out.print("data not insert successfully");						}
		}
		else {
			System.out.println("Something Problem");
		}
	}

}
