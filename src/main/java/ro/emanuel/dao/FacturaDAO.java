package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Factura;

public class FacturaDAO {

	public static Factura getFacturaById(int id) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String query = "SELECT f.*, p.nume FROM factura f JOIN pacient p ON f.pacient_id = p.pacient_id WHERE f.factura_id = " + id;
		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery(query);

		boolean exists = rs.next();

		if (exists == true) {
			return new Factura(
				rs.getInt("factura_id"),
				rs.getInt("pacient_id"),
				rs.getString("nume"),
				rs.getDate("factura_data"),
				rs.getInt("cost"),
				rs.getString("metoda_plata"),
				rs.getString("factura_status")
			);
		}

		return null;
	}

	public static ArrayList<Factura> getAll() throws ClassNotFoundException, SQLException {

		ArrayList<Factura> result = new ArrayList<Factura>();

		Connection con = DBHelper.getConnection();

		String query = "SELECT f.*, p.nume FROM factura f JOIN pacient p ON f.pacient_id = p.pacient_id";
		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery(query);

		while (rs.next()) {
			Factura f = new Factura();

			f.setFacturaId(rs.getInt("factura_id"));
			f.setPacientId(rs.getInt("pacient_id"));
			f.setPacientNume(rs.getString("nume"));
			f.setFacturaData(rs.getDate("factura_data"));
			f.setCost(rs.getInt("cost"));
			f.setMetodaPlata(rs.getString("metoda_plata"));
			f.setFacturaStatus(rs.getString("factura_status"));

			result.add(f);
		}

		return result;
	}

	public static void create(Factura x) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String insertQuery = "INSERT INTO factura (pacient_id, factura_data, cost, metoda_plata, factura_status) VALUES (?, ?, ?, ?, ?)";

		PreparedStatement ps = con.prepareStatement(insertQuery);
		ps.setInt(1, x.getPacientId());
		ps.setDate(2, x.getFacturaData());
		ps.setInt(3, x.getCost());
		ps.setString(4, x.getMetodaPlata());
		ps.setString(5, x.getFacturaStatus());

		ps.executeUpdate();

		DBHelper.closeConnection();
	}

	public static void update(Factura f) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String updateQuery = "UPDATE factura SET pacient_id=?, factura_data=?, cost=?, metoda_plata=?, factura_status=? WHERE factura_id=?";

		PreparedStatement ps = con.prepareStatement(updateQuery);

		ps.setInt(1, f.getPacientId());
		ps.setDate(2, f.getFacturaData());
		ps.setInt(3, f.getCost());
		ps.setString(4, f.getMetodaPlata());
		ps.setString(5, f.getFacturaStatus());
		ps.setInt(6, f.getFacturaId());

		ps.executeUpdate();

		DBHelper.closeConnection();
	}

	public static void delete(int id) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String query = "DELETE FROM factura WHERE factura_id = " + id;

		PreparedStatement stmt = con.prepareStatement(query);

		stmt.executeUpdate();

		DBHelper.closeConnection();
	}
}