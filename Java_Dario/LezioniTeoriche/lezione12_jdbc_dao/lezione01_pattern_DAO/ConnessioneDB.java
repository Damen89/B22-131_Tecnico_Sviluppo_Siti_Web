package lezione01_pattern_DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnessioneDB {
	
	private static final String URL = "jdbc:mysql://127.0.0.1:3306/db131";
	private static final String USER = "app131";
	private static final String PASS = "db131!";
	
	private static Connection connection = null;
	
	public Connection getConn() {
		return connection;
	}
	
	
	public void connetti() {
		
		try {
		
			this.connection = DriverManager.getConnection(URL, USER, PASS);
			System.out.println("Connessione Avvenuta");

		} catch (SQLException e) {
			
			System.out.println("Impossibile connettere");
			e.printStackTrace();
		
		}
	}
	
	public void disconnetti() {
		if(this.connection != null) {
			
			try {
				this.connection.close();
			} catch (SQLException e) {
				System.out.println("Si è verificato un errore");
				e.printStackTrace();
			}
		}
	}
}
