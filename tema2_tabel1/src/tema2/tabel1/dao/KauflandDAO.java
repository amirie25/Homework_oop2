package tema2.tabel1.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import tema2.tabel1.helpers.DBHelper;
import tema2.tabel1.pojo.Kaufland;

public class KauflandDAO {

	public static ArrayList<Kaufland> getAll() throws SQLException {

		Connection conn = DBHelper.getConnection();

		Statement stmt = conn.createStatement();

		ArrayList<Kaufland> result = new ArrayList<Kaufland>();
		String query = "select * from tabel1";
		ResultSet rs = stmt.executeQuery(query);

		while (rs.next()) {
			int id = rs.getInt("id");
			String name = rs.getString("name");
			String mail = rs.getString("mail");
			int code = rs.getInt("code");

			Kaufland k = new Kaufland(id, name, mail, code);

			result.add(k);
		}

		DBHelper.closeConnection();

		return result;
	}
	
	public static void createClient(Kaufland kaufland) throws SQLException {
		
		Connection conn = DBHelper.getConnection();
		
		
		String query = "insert into tabel1(name, mail, code) values (?,?,?)";
		PreparedStatement stmt = conn.prepareStatement(query);
		
		
		stmt.setString(1, kaufland.getName());
		
		stmt.setString(2, kaufland.getMail());
		
		stmt.setInt(3, kaufland.getCode());
		
		stmt.executeUpdate();
		
		DBHelper.closeConnection();
	}
	
	public static boolean deleteClient(int id) throws SQLException {
		
		Connection conn = DBHelper.getConnection();
		
		String query = "delete from tabel1 where id = " + id;
		
		Statement stmt = conn.createStatement();
		int affectedRows = stmt.executeUpdate(query);
		
		DBHelper.closeConnection();
		
		if(affectedRows > 0)
			return true;
		return false;
	}
	
	public static void update(Kaufland u) throws SQLException {
		
		Connection conn = DBHelper.getConnection();
		String query = "update tabel1 set name = ?, mail = ?, code = ? where id = ?";
		PreparedStatement p = conn.prepareStatement(query);
		
		p.setString(1, u.getName());
		p.setString(2, u.getMail());
		p.setInt(3, u.getCode());
		p.setInt(4, u.getId());
		
		p.executeUpdate();
		
		DBHelper.closeConnection();
		
	}

}
