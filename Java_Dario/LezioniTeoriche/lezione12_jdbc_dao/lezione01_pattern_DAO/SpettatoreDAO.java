package lezione01_pattern_DAO;

import java.util.List;

//Il DAO (Data Access Object) deve essere un'interfaccia contenente tutti i metodi per svolgere il CRUD (Create Read Update Delete)
public interface SpettatoreDAO {
	
	String GET_ALL = "Select * from spettatori";
	String GET_SPETT_BY_NUMBIGL = "Select * from spettatori where numero_biglietto=?";
	String ADD = "insert into spettatori (nome, email, numero_biglietto) values (?,?,?)";
	
	
	List<Spettatore> getAllSpettatori(); //Read
	Spettatore getSpettatoreByNumeroBiglietto(int numeroBiglietto); //Read
	void addSpettatore(Spettatore spett); //Create
	void updateSpettatore(Spettatore spett); //Update
	void deleteSpettatore(Spettatore spett); //Delete
	void addSpettatori(List<Spettatore> spetts);
}
