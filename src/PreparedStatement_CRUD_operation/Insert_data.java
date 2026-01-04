package PreparedStatement_CRUD_operation;
import java.sql.*;
import java.util.*;
public class Insert_data {

	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest","root","Saurabh2003");
		if(con!=null)
		{
			System.out.println("Enter name id sal");
			String name=sc.next();
			int id=sc.nextInt();
			int sal=sc.nextInt();
			
			PreparedStatement st=con.prepareStatement("insert into emp values(?,?,?)");
//			st.setInt(1,2);
//			st.setString(2,"ram");
//			st.setInt(3, 100);
			 st.setInt(1, id);
			 st.setString(2, name);
			 st.setInt(3,sal);
			int v=st.executeUpdate();
			if(v>0)
			{
				System.out.println("data inset done");
			}
			
		}
		else {
			System.out.println("Some problem is there");
		}
	}

}
