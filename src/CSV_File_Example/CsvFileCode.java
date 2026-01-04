package CSV_File_Example;

import java.sql.*;
import java.io.*;

public class CsvFileCode {

	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTest", "root", "Saurabh2003");
		if (con != null) {
			FileReader f = new FileReader("D:\\JDBC_Connector\\TextCsv.csv");
			BufferedReader br = new BufferedReader(f);
			String line = null;
			boolean flag = false;
			// Display file data
//			String data;
//			while((data=br.readLine())!=null)
//			{
//				System.out.println(data);
//			}

			// to add data in database
			while ((line = br.readLine()) != null) {
				String cols[] = line.split(",");
				PreparedStatement stmt = con.prepareStatement("insert into emp values(?,?,?)");
				stmt.setInt(1, Integer.parseInt(cols[0]));
				stmt.setString(2, cols[1]);
				stmt.setInt(3, Integer.parseInt(cols[2]));
				int value = stmt.executeUpdate();
				if (value > 0) {
					flag = true;
				}
			}
			if (flag) {
				System.out.println("File uploaded");
			} else {
				System.out.println("File not uploaded");
			}

		} else {
			System.out.println("Something is wrong");
		}
	}

}
