package lezione09_interfacce;

//L'interfaccia è un contratto che stabilisce i metodi, il comportamento della classe che la implementerà.
//Non c'è costruttore -> non utilizzo la parola chiave new
//Tutti i metodi sono public abstract(di default)
//Tutti gli attibuti sono public static final (di default) --> solo costanti
//Una classe può implementare più interfacce
//Una interfaccia può estendere altre interfacce
public interface Calcolabile {

	//metodi astratti
	double calcolaArea();
	
	
	//sviluppa il perimetro sotto formato double di varie figure.
	//@params {lati} numero di lati del poligono. Se non forniti rivolgersi al metodo calcolaPerimetro a firma vuota. 
	//Ovviamente anche i metodi che non mi servono devono essere implementati dalla classe che implementa l'interfaccia. --> Interfacce precise, pochi metodi, verticali (molto specifiche)
	//Overload dei metodi è possibile, è lecito ma ha un costo. Dovrò implementare tutti i metodi
	double calcolaPerimetro(double lati);
	double calcolaPerimetro();
	//ATT: molta attenzione nello sviluppare i metodi 
}
