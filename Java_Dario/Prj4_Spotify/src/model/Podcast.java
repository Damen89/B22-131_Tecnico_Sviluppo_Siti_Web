package model;

public class Podcast extends Brano{

	private String conduzione;
	private int episodio;
	
	
	public Podcast(String titolo, String conduzione, int episodio, int durataSecondi) {
		super(titolo, durataSecondi);
		this.conduzione = conduzione;
		this.episodio = episodio;
	}

	@Override
	public String descrizione() {
		return "[Podcast]: " + getTitolo() + " Ep: " + episodio + " con " + conduzione;
	}

	@Override
	public String tipo() {return "Podcast";};
}
