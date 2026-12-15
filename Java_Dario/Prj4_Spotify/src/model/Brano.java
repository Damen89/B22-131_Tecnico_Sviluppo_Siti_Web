package model;

import java.util.Objects;

public abstract class Brano implements Riproducibile{
	
	private static int contatore = 0;
	
	private final int id;
	private String titolo;
	private int durataSecondi;
	
	public Brano(String titolo, int durataSecondi) {
		this.id = ++contatore;
		setTitolo(titolo);
		setDurata(durataSecondi);
	}

	public int getId() {return id;}
	public String getTitolo() {return titolo;}
	public int getDurata() {return durataSecondi;}

	public void setTitolo(String titolo) {
		if(titolo == null || titolo.isBlank()) {
			throw new IllegalArgumentException("Il titolo non può essere vuoto");
		}
		this.titolo = titolo.trim();
	}

	public void setDurata(int durataSecondi) {
		if(durataSecondi < 0 || durataSecondi > 4 * 3600) throw new IllegalArgumentException("Durata non valida");
		
		this.durataSecondi = durataSecondi;
	}
	
	
	public String durataFormattata() {
		String durata = durataSecondi / 60 + ":" + String.format("%02d", durataSecondi % 60);		
		return durata;
	}
	
	//Metodi astratti per la classe astratta. Quindi tutte le classi che ereditano (sottoclassi) saranno obbligate ad implementare questo metodo
	public abstract String descrizione();
	public abstract String tipo();

	
	//Questo metodo arriva dall'interfaccia "Riproducibile"
	@Override
	public String riproduci() {
		return "Stai riproducendo: " + titolo;
	}

	
	//DUe brani sono identici se hanno stesso titolo e stessa durata
	@Override
	public boolean equals(Object o) {
		if(this == o) {return true;} 
		if(!(o instanceof Brano)) {return false;}
		Brano altro = (Brano) o;
		return this.titolo.equals(altro.titolo) && (this.durataSecondi == altro.durataSecondi);
	}
	
	//due brani sono identici se hanno lo stesso hashcode
	@Override
	public int hashCode() {
		//Att: bisogna fare l'import di Objects
		return Objects.hash(titolo, durataSecondi);
	}

	@Override
	public String toString() {
		return "Brano [id=" + id + ", titolo=" + titolo + ", durata=" + durataFormattata() + "]";
	}
}
