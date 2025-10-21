package tema2.tabel2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import tema2.tabel2.helpers.DBHelper;
import tema2.tabel2.pojo.Biblioteca;

public class BibliotecaDAO {

	public static ArrayList<Biblioteca> getAll() throws SQLException {

		Connection conn = DBHelper.getConnection();

		Statement stmt = conn.createStatement();

		ArrayList<Biblioteca> result = new ArrayList<Biblioteca>();
		String query = "select * from tabel1";
		ResultSet rs = stmt.executeQuery(query);

		while (rs.next()) {
			int id = rs.getInt("id");
			int numread = rs.getInt("name");
			String name = rs.getString("mail");
			String author = rs.getString("code");

			Biblioteca b = new Biblioteca(id, numread, name, author);

			result.add(b);
		}

		DBHelper.closeConnection();

		return result;
	}

	public static void createBook(Biblioteca Biblioteca) throws SQLException {

		Connection conn = DBHelper.getConnection();

		String query = "insert into tabel1(numread, name, author) values (?,?,?)";
		PreparedStatement stmt = conn.prepareStatement(query);

		stmt.setInt(1, Biblioteca.getReaders());

		stmt.setString(2, Biblioteca.getName());

		stmt.setString(3, Biblioteca.getAuthor());

		stmt.executeUpdate();

		DBHelper.closeConnection();
	}

	public static boolean deleteBook(int id) throws SQLException {

		Connection conn = DBHelper.getConnection();

		String query = "delete from tabel2 where id = " + id;

		Statement stmt = conn.createStatement();
		int affectedRows = stmt.executeUpdate(query);

		DBHelper.closeConnection();

		if (affectedRows > 0)
			return true;
		return false;
	}

	public static void update(Biblioteca u) throws SQLException {

		Connection conn = DBHelper.getConnection();
		String query = "update tabel2 set numread = ?, name = ?, author = ? where id = ?";
		PreparedStatement p = conn.prepareStatement(query);

		p.setInt(1, u.getReaders());
		p.setString(2, u.getName());
		p.setString(3, u.getAuthor());
		p.setInt(4, u.getId());

		p.executeUpdate();

		DBHelper.closeConnection();

	}

}
