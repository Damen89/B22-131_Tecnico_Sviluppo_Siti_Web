package lezione11_ENUM;

public class Main {
	public static void main(String[] args) {
		GiornoSettimana oggi = GiornoSettimana.MARTEDì;
		System.out.println("Oggi è " + oggi);
				
		Colore primoColore = Colore.BLUE;
		System.out.println("Il primo colore è " + primoColore.getNomeITA());
		
		Colore secondoColore = Colore.RED;
		System.out.println("Il secondo colore è " + secondoColore.getNomeITA());
		
		double risultato = Operazione.PRODOTTO.calcola(5, 4);
		System.out.println(risultato);
	}
}
