package Helpers;
import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
	private static final String URL = "jdbc:mysql://localhost:3306/sysme?useSSL=false&allowPublicKeyRetrieval=true";
	private static final String USER = "root";
	private static final String PASSWORD = "root";
	
	public Connection Connect() {
		try { 
			return DriverManager.getConnection(URL,USER,PASSWORD);
		}
		catch(Exception  e) {
            throw new RuntimeException(e.getMessage());
		}
	}
}
