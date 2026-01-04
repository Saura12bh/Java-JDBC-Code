package PreparedStatement_CRUD_operation;
import java.util.*;
import java.sql.*;
public class Delete_Update_Data {

	public static void main(String[] args) throws Exception {
		
		Scanner sc=new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest","root","Saurabh2003");
		if(con!=null)
		{
			System.out.println("enter id for delete emp");
			int id=sc.nextInt();
			String name="sai";
			int sal=1234;
			
//			PreparedStatement st = con.prepareStatement("delete from emp where id=?");
//            st.setInt(1, id);

			PreparedStatement st=con.prepareStatement("update emp set name=? ,sal=? where id=?");
			st.setString(1,name);
			st.setInt(2, sal);
			st.setInt(3, id);
			int v=st.executeUpdate();
			if(v>0)
			{
				System.out.print("Emp update");
			}
			else {
				System.out.println("Not update");
			}
			
		}
		else {
			System.out.println("Some problem is thire");
		}
	}

}
