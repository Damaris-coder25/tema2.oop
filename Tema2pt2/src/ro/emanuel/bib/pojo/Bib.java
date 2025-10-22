package ro.emanuel.bib.pojo;

public class Bib {
	
	private int id;
	private String carte;
	private String autor;
	private int cod;
	
	public Bib(int id, String carte, String autor, int cod) {
		super();
		this.id = id;
		this.carte = carte;
		this.autor = autor;
		this.cod = cod;
	}
	
	public Bib(String carte, String autor, int cod) {
		this.carte = carte;
		this.autor = autor;
		this.cod = cod;
	}

	public Bib() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCarte() {
		return carte;
	}

	public void setCarte(String carte) {
		this.carte = carte;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getCod() {
		return cod;
	}

	public void setCod(int cod) {
		this.cod = cod;
	}
	

}
