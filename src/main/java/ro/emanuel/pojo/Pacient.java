package ro.emanuel.pojo;

import java.sql.Date;

public class Pacient {

	private int pacientId;
	private String nume;
	private String sex;
	private Date dataNasterii;
	private String telefon;

	public Pacient() {
		super();
	}

	public Pacient(int pacientId, String nume, String sex, Date dataNasterii, String telefon) {
		super();
		this.pacientId = pacientId;
		this.nume = nume;
		this.sex = sex;
		this.dataNasterii = dataNasterii;
		this.telefon = telefon;
	}

	public int getPacientId() {
		return pacientId;
	}
	public void setPacientId(int pacientId) {
		this.pacientId = pacientId;
	}
	public String getNume() {
		return nume;
	}
	public void setNume(String nume) {
		this.nume = nume;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public Date getDataNasterii() {
		return dataNasterii;
	}
	public void setDataNasterii(Date dataNasterii) {
		this.dataNasterii = dataNasterii;
	}
	public String getTelefon() {
		return telefon;
	}
	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}
}