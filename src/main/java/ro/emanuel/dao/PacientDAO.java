package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Pacient;

public class PacientDAO {

	public static Pacient getPacientById(int id) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String query = "SELECT * FROM pacient WHERE pacient_id = " + id;
		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery(query);

		boolean exists = rs.next();

		if (exists == true) {
			return new Pacient(
				rs.getInt("pacient_id"),
				rs.getString("nume"),
				rs.getString("sex"),
				rs.getDate("data_nasterii"),
				rs.getString("telefon")
			);
		}

		return null;
	}

	public static ArrayList<Pacient> getAll() throws ClassNotFoundException, SQLException {

		ArrayList<Pacient> result = new ArrayList<Pacient>();

		Connection con = DBHelper.getConnection();

		String query = "SELECT * FROM pacient";
		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery(query);

		while (rs.next()) {
			Pacient p = new Pacient();

			p.setPacientId(rs.getInt("pacient_id"));
			p.setNume(rs.getString("nume"));
			p.setSex(rs.getString("sex"));
			p.setDataNasterii(rs.getDate("data_nasterii"));
			p.setTelefon(rs.getString("telefon"));

			result.add(p);
		}

		return result;
	}

	public static void create(Pacient x) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String insertQuery = "INSERT INTO pacient (nume, sex, data_nasterii, telefon) VALUES (?, ?, ?, ?)";

		PreparedStatement ps = con.prepareStatement(insertQuery);
		ps.setString(1, x.getNume());
		ps.setString(2, x.getSex());
		ps.setDate(3, x.getDataNasterii());
		ps.setString(4, x.getTelefon());

		ps.executeUpdate();

		DBHelper.closeConnection();
	}

	public static void update(Pacient p) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String updateQuery = "UPDATE pacient SET nume=?, sex=?, data_nasterii=?, telefon=? WHERE pacient_id=?";

		PreparedStatement ps = con.prepareStatement(updateQuery);

		ps.setString(1, p.getNume());
		ps.setString(2, p.getSex());
		ps.setDate(3, p.getDataNasterii());
		ps.setString(4, p.getTelefon());
		ps.setInt(5, p.getPacientId());

		ps.executeUpdate();

		DBHelper.closeConnection();
	}

	public static void delete(int id) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String query = "DELETE FROM pacient WHERE pacient_id = " + id;

		PreparedStatement stmt = con.prepareStatement(query);

		stmt.executeUpdate();

		DBHelper.closeConnection();
	}
}