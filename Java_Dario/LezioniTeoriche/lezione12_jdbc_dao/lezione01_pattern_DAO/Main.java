package lezione01_pattern_DAO;

public class Main {
	public static void main(String[] args) {

		//Accoppiamento TIGHT (sconsigliato con i DAO)
//		SpettatoreDAOImpl spettDAOImpl = new SpettatoreDAOImpl();
		
		//Accoppiamento LOOSE (da preferire nell'uso del DAO)
		SpettatoreDAO spettDAO = new SpettatoreDAOImpl();
		
		Spettatore s1 = new Spettatore("Pippo Rossi", "pipporossi@mail.com", 1);
		Spettatore s2 = new Spettatore("Anna Verdi", "annaverdi@mail.com", 2);
		
		
		spettDAO.addSpettatore(s2);
		spettDAO.addSpettatore(s1);
		
		System.out.println(spettDAO.getAllSpettatori());
	}
}
