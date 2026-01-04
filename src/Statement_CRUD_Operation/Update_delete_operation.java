package Statement_CRUD_Operation;
import java.util.*;
import java.sql.*;
public class Update_delete_operation {

	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest","root","Saurabh2003");
		if(con!=null)
		{
//			System.out.println("Enter id for the delet emp record");
//			int id=sc.nextInt();
//			Statement st=con.createStatement();
//			int v=st.executeUpdate("delete from emp where id="+id+"");
//			if(v>0)
//			{
//				System.out.println("emp data delete sucessfully..");
//			}
//			else {
//				System.out.println("emp data not delete sucessfully..");
//			}
			
			System.out.println("enter id of emp to update data");
			int id=sc.nextInt();
			
			System.out.println("Enter salary and name");
			int sal=sc.nextInt();
			String name=sc.next();
			
			Statement st=con.createStatement();
			int v=st.executeUpdate("update emp set name='"+name+"',sal="+sal+" where id="+id+"");
			
			if(v>0)
			{
				System.out.println("update sucessfully");
			}
			else {
				System.out.println("update not sucessfully");
			}
			
			
		}

	}

}
