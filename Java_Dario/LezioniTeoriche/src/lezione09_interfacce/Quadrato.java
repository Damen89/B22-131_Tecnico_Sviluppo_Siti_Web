package lezione09_interfacce;

//In questo caso è inutile implementare Calcolabile e Presentabile dentro Quadrato quando lo fa già Rettangolo
public class Quadrato extends Rettangolo implements Comparable<Quadrato>{

	private double lato;
	
	public Quadrato(double lato) {
		super(lato, lato);
		this.lato = lato;
	}

	//Il metodo compareTo (Quadrato altroQuadrato) restituisce un valore
	//< 0 se Quadrato viene creato prima di altroQuadrato
	//= 0 se Quadrato è uguale ad altroQuadrato (caso particolare di uguaglianza)
	//> 0 se Quadrato viene creato dopo di altroQuadrato
	//Il metodo compareTo mi permette di ordinare gli oggetti 
	
	
	
	@Override
	public int compareTo(Quadrato altroQuadrato) {
		int cmp = Double.compare(this.lato, altroQuadrato.lato);
		if(cmp != 0) {return cmp;};
		return 0;
	}

}
