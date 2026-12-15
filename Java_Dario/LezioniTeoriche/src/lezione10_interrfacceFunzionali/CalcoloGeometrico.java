package lezione10_interrfacceFunzionali;

//Interfacce Funzionali:
//Interfacce con un solo metodo (SAM = Single Abstract Method)

//L'interfaccia in questo caso mi dice che c'è "solo una cosa da fare". Implementerò attraverso le LAMBDA

@FunctionalInterface //annotation opzionale ma utile se sbaglio ad inserire un altro metodo
public interface CalcoloGeometrico {
	
	double calcola(double a, double b);
	
	//I metodi di DEFAULT non contano
	default String info(double a, double b) {
		return "Il risultato ottenuto con il metodo calcola vale: " + calcola(a, b);
	}

	//Anche i metodi STATIC non contano
	static CalcoloGeometrico areaRettangolo() {
		
		return (a,b) -> a*b;
	}
}
