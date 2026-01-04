package BasicJDBC_Code;

import java.sql.*;

public class Driver_Connection_Example {
	public static void main(String[] args) throws Exception {

		// class.for(drivver); ya statement mul samjt oads MySQL JDBC driver into
		// memory.
		// Registers it automatically with DriverManager.

		//🧠 Why needed?
		//Because without a driver, Java doesn’t know how to talk to MySQL.
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("driver connection successfully");
			
		// compalsary ahe ki kont tri excepton handle kraych
		// 1st paramter connection string ahe 2nd user id 3rd password
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest", "root", "Saurabh2003");
		// jr yethe connection tyar zal tr con madhe kahi tri return hot jr nahi zal
		// mhnaych connection zal nahi
		if (con != null) {
			
			//If successful, con holds the live connection to your DB.
			System.out.println(con);
			System.out.println("Connection sucessfully");
		} else {
			System.out.println("Some prb occur");
		}
	}
}
