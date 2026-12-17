package lezione01_pattern_DAO;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {

		//Accoppiamento TIGHT (sconsigliato con i DAO)
//		SpettatoreDAOImpl spettDAOImpl = new SpettatoreDAOImpl();
		
		//Accoppiamento LOOSE (da preferire nell'uso del DAO)
//		SpettatoreDAO spettDAO = new SpettatoreDAOImpl();
//		
//		Spettatore s1 = new Spettatore("Pippo Rossi", "pipporossi@mail.com", 1);
//		Spettatore s2 = new Spettatore("Anna Verdi", "annaverdi@mail.com", 2);

		SpettatoreDAO spettDAO = new SpettatoreDAOImplSQL();
		
		List<Spettatore> spettatoriPresenti = new ArrayList<>();
		
		spettatoriPresenti = spettDAO.getAllSpettatori();
		
		for (Spettatore s : spettatoriPresenti) {
			System.out.println(s);
		}
		
	
		System.out.println("=== Ricerca Spettatore per Numero Biglietto ===");
		System.out.println(spettDAO.getSpettatoreByNumeroBiglietto(1003));
		
	}
}
