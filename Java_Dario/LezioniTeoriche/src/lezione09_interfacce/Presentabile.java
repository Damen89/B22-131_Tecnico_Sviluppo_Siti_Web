package lezione09_interfacce;

public interface Presentabile{

	//Da Java8 e tutte le versioni successive è possibile dichiarare delle variabili di istanza in un'interfaccia. Queste variabili sono di default public static final
	
	int VALORE_COSTANTE = 42;
	

	String presentaForma();

	//Da Java8 è possibile inserire un metodo di default che consente di estendere le interfacce senza dover modificare tutte le classi che le implementano
	default void metodoNuovo() {
		//Con il metodo di default inserisco l'implementazione esattamente qui dove lo dichiaro e non nella classe che implementa l'interfaccia
		System.out.println("Questo è il nuovo metodo di default. Sto richiamando il metodo presenta Forma implementato in ogni classe :::: \n" + presentaForma());
	};
	
}
