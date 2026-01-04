package Statement_CRUD_Operation;
import java.sql.*;
public class ResultSet_Select_ExecuteQuery {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest","root","Saurabh2003");
			if(con!=null)
			{
				Statement st=con.createStatement();
				ResultSet rs=st.executeQuery("select * from emp");
				while(rs.next())
				{
//					System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getInt(3));
					System.out.println(rs.getInt("id")+"\t"+rs.getString("name")+"\t"+rs.getInt("sal"));
				}
			}
			else {
				System.out.println("Something problem");
			}
	}

}
