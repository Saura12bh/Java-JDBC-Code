package PreparedStatement_CRUD_operation;

import java.sql.*;

public class Fetch_data {

	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest", "root", "Saurabh2003");
		if (con != null) {
			PreparedStatement st = con.prepareStatement("select * from emp");
			ResultSet rs = st.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3));
			   
			}

		}

	}

}
