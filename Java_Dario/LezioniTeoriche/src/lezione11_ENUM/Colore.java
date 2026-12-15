package lezione11_ENUM;

//Enum sono un set di costanti; un insieme fisso di valori. Utili a definire costanti
public enum Colore {
	//Visto che uso un "alias" devo implementare il costruttore
	RED("rosso"),
	GREEN("verde"),
	BLUE("blu"),
	WHITE("bianco"),
	ORANGE("arancione"),
	BLACK("nero"),
	YELLOW("giallo");
	
	private String nomeITA;
	
	private Colore(String nomeITA) {
		this.nomeITA = nomeITA;
	}
	
	public String getNomeITA() {
		return nomeITA;
	}
}
