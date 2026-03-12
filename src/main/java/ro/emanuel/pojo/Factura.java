package ro.emanuel.pojo;

import java.sql.Date;

public class Factura {

	private int facturaId;
	private int pacientId;
	private String pacientNume;
	private Date facturaData;
	private int cost;
	private String metodaPlata;
	private String facturaStatus;

	public Factura() {
		super();
	}

	public Factura(int facturaId, int pacientId, String pacientNume, Date facturaData, int cost, String metodaPlata, String facturaStatus) {
		super();
		this.facturaId = facturaId;
		this.pacientId = pacientId;
		this.pacientNume = pacientNume;
		this.facturaData = facturaData;
		this.cost = cost;
		this.metodaPlata = metodaPlata;
		this.facturaStatus = facturaStatus;
	}

	public int getFacturaId() {
		return facturaId;
	}
	public void setFacturaId(int facturaId) {
		this.facturaId = facturaId;
	}
	public int getPacientId() {
		return pacientId;
	}
	public void setPacientId(int pacientId) {
		this.pacientId = pacientId;
	}
	public String getPacientNume() {
		return pacientNume;
	}
	public void setPacientNume(String pacientNume) {
		this.pacientNume = pacientNume;
	}
	public Date getFacturaData() {
		return facturaData;
	}
	public void setFacturaData(Date facturaData) {
		this.facturaData = facturaData;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public String getMetodaPlata() {
		return metodaPlata;
	}
	public void setMetodaPlata(String metodaPlata) {
		this.metodaPlata = metodaPlata;
	}
	public String getFacturaStatus() {
		return facturaStatus;
	}
	public void setFacturaStatus(String facturaStatus) {
		this.facturaStatus = facturaStatus;
	}
}