package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Inventar;

public class InventarDAO {

	public static Inventar getInventarById(int id) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String query = "SELECT * FROM inventar WHERE id = " + id;
		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery(query);

		boolean exists = rs.next();

		if (exists == true) {
			return new Inventar(
				rs.getInt("id"),
				rs.getString("nume"),
				rs.getString("categorie"),
				rs.getInt("cantitate"),
				rs.getInt("prag_minim")
			);
		}

		return null;
	}

	public static ArrayList<Inventar> getAll() throws ClassNotFoundException, SQLException {

		ArrayList<Inventar> result = new ArrayList<Inventar>();

		Connection con = DBHelper.getConnection();

		String query = "SELECT * FROM inventar";
		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery(query);

		while (rs.next()) {
			Inventar i = new Inventar();

			i.setId(rs.getInt("id"));
			i.setNume(rs.getString("nume"));
			i.setCategorie(rs.getString("categorie"));
			i.setCantitate(rs.getInt("cantitate"));
			i.setPragMinim(rs.getInt("prag_minim"));

			result.add(i);
		}

		return result;
	}

	public static void create(Inventar x) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String insertQuery = "INSERT INTO inventar (nume, categorie, cantitate, prag_minim) VALUES (?, ?, ?, ?)";

		PreparedStatement ps = con.prepareStatement(insertQuery);
		ps.setString(1, x.getNume());
		ps.setString(2, x.getCategorie());
		ps.setInt(3, x.getCantitate());
		ps.setInt(4, x.getPragMinim());

		ps.executeUpdate();

		DBHelper.closeConnection();
	}

	public static void update(Inventar i) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String updateQuery = "UPDATE inventar SET nume=?, categorie=?, cantitate=?, prag_minim=? WHERE id=?";

		PreparedStatement ps = con.prepareStatement(updateQuery);

		ps.setString(1, i.getNume());
		ps.setString(2, i.getCategorie());
		ps.setInt(3, i.getCantitate());
		ps.setInt(4, i.getPragMinim());
		ps.setInt(5, i.getId());

		ps.executeUpdate();

		DBHelper.closeConnection();
	}

	public static void delete(int id) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String query = "DELETE FROM inventar WHERE id = " + id;

		PreparedStatement stmt = con.prepareStatement(query);

		stmt.executeUpdate();

		DBHelper.closeConnection();
	}
}