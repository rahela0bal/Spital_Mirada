package ro.emanuel.pojo;

public class Inventar {

	private int id;
	private String nume;
	private String categorie;
	private int cantitate;
	private int pragMinim;

	public Inventar() {
		super();
	}

	public Inventar(int id, String nume, String categorie, int cantitate, int pragMinim) {
		super();
		this.id = id;
		this.nume = nume;
		this.categorie = categorie;
		this.cantitate = cantitate;
		this.pragMinim = pragMinim;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNume() {
		return nume;
	}
	public void setNume(String nume) {
		this.nume = nume;
	}
	public String getCategorie() {
		return categorie;
	}
	public void setCategorie(String categorie) {
		this.categorie = categorie;
	}
	public int getCantitate() {
		return cantitate;
	}
	public void setCantitate(int cantitate) {
		this.cantitate = cantitate;
	}
	public int getPragMinim() {
		return pragMinim;
	}
	public void setPragMinim(int pragMinim) {
		this.pragMinim = pragMinim;
	}
}