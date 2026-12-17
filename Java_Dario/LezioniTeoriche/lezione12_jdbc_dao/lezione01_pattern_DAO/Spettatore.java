package lezione01_pattern_DAO;

import java.util.Date;

public class Spettatore {
	private String nome;
	private String email;
	private int numeroBiglietto;
	
	

	public Spettatore() {}

	public Spettatore(String nome, String email, int numeroBiglietto) {
		this.nome = nome;
		this.email = email;
		this.numeroBiglietto = numeroBiglietto;
	}

	public String getNome() {return nome;}

	public String getEmail() {return email;}

	public int getNumeroBiglietto() {return numeroBiglietto;}
	
	

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setNumeroBiglietto(int numeroBiglietto) {
		this.numeroBiglietto = numeroBiglietto;
	}

	@Override
	public String toString() {
		return "Spettatore [nome=" + nome + ", email=" + email + ", numeroBiglietto=" + numeroBiglietto + "]";
	}

	
		
}
