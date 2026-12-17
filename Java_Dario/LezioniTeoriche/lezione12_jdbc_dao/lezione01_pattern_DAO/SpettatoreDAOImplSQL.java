package lezione01_pattern_DAO;

import java.util.List;

public class SpettatoreDAOImplSQL implements SpettatoreDAO{

	@Override
	public List<Spettatore> getAllSpettatori() {
		String sql = "SELECT * from Spettatori";
		
		return null;
	}

	@Override
	public Spettatore getSpettatoreByNumeroBiglietto(int numeroBiglietto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void addSpettatore(Spettatore spett) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateSpettatore(Spettatore spett) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteSpettatore(Spettatore spett) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void addSpettatori(List<Spettatore> spetts) {
		// TODO Auto-generated method stub
		
	}

	
}
