package cs112.project2.CountryGDP;

import java.sql.*;

public class DatabaseHelper {

	private static final String DB_URL = "jdbc:sqlite:src/main/resources/CountryGDP.db";

	public static void createTable() {
		try {
			Connection conn = DriverManager.getConnection(DB_URL);
			Statement stmt = conn.createStatement();
			stmt.execute(
				"CREATE TABLE IF NOT EXISTS \"Country GDP\" (" +
				"\"Country\" TEXT, " +
				"\"GDP\" INTEGER, " +
				"\"Rank\" INTEGER, " +
				"\"Growth\" NUMERIC, " +
				"\"GDP Full Value\" NUMERIC, " +
				"\"GDP Per Capita\" INTEGER)"
			);
			conn.close();
		} catch(SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public static void saveAll(MyLinkedList<Country> list) {
		try {
			Connection conn = DriverManager.getConnection(DB_URL);
			conn.createStatement().execute("DELETE FROM \"Country GDP\"");
			PreparedStatement ps = conn.prepareStatement(
				"INSERT INTO \"Country GDP\" VALUES (?,?,?,?,?,?)"
			);
			for(int i = 0; i < list.getSize(); i++) {
				Country c = list.get(i);
				ps.setString(1, c.getcountry());
				ps.setInt(2, c.getGDP());
				ps.setInt(3, c.getRank());
				ps.setDouble(4, c.getGrowth());
				ps.setLong(5, c.GDPFullValue());
				ps.setLong(6, c.GDPPerCapita());
				ps.executeUpdate();
			}
			conn.close();
		} catch(SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	public static MyLinkedList<Country> loadAll() {
		MyLinkedList<Country> list = new MyLinkedList<>();
		try {
			Connection conn = DriverManager.getConnection(DB_URL);
			ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM \"Country GDP\"");
			while(rs.next()) {
				list.add(new Country(
					rs.getString("Country"),
					rs.getInt("GDP"),
					rs.getInt("Rank"),
					rs.getDouble("Growth"),
					rs.getLong("GDP Full Value"),
					rs.getLong("GDP Per Capita")
				));
			}
			conn.close();
		} catch(SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}
		return list;
	}
}