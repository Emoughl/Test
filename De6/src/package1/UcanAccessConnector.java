package package1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class UcanAccessConnector {
	private static Connection connection;

	static {
		String driverName = "net.ucanaccess.jdbc.UcanaccessDriver";
		String path = "D:\\Java\\De6\\db.accdb";
		String url = "jdbc:ucanaccess://" + path;
		try {
			Class.forName(driverName);
			connection = DriverManager.getConnection(url);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		return connection;
	}

	public static void main(String[] args) {
		Connection c = UcanAccessConnector.getConnection();
	}
}
