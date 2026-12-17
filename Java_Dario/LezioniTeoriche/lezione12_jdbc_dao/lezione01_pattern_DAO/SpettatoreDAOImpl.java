package lezione01_pattern_DAO;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SpettatoreDAOImpl implements SpettatoreDAO{

	private List<Spettatore> listaSpettatori;

	public SpettatoreDAOImpl() {
		this.listaSpettatori = new ArrayList<>();
	}

	
	
	@Override
	public List<Spettatore> getAllSpettatori() {
		return new ArrayList<>(listaSpettatori);
	}

	@Override
	public Spettatore getSpettatoreByNumeroBiglietto(int numeroBiglietto) {
//		for (Spettatore spett : listaSpettatori) {
//			if(spett.getNumeroBiglietto() == numeroBiglietto) {
//				return spett;
//			}
//		}
//		return null;
		
		return listaSpettatori.stream()
				.filter(spett -> spett.getNumeroBiglietto() == numeroBiglietto)
				.findFirst()
				.orElse(null);
	}

	@Override
	public void addSpettatore(Spettatore spett) {
		listaSpettatori.add(spett);	
	}

	@Override
	public void updateSpettatore(Spettatore spett) {
		
	}

	@Override
	public void deleteSpettatore(Spettatore spett) {
		
	}

	@Override
	public void addSpettatori(List<Spettatore> spetts) {
		listaSpettatori.addAll(spetts);
	}

	
	
	
}
