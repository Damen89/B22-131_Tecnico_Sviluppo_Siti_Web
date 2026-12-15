package lezione10_interrfacceFunzionali;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class MainFunctionalInterface {
	public static void main(String[] args) {
		
		//Posso fare uso delle interfacce fuinzionali in più modi
		
//		a) classe concreta 
		PerimetroRettangolo perimetro1 = new PerimetroRettangolo();
		System.out.println(perimetro1.calcola(4, 3));
		
//		b) classe anonima -- NO NO NO
		CalcoloGeometrico perimetro2 = new CalcoloGeometrico() {
			
			@Override
			public double calcola(double base, double altezza) {
				// TODO Auto-generated method stub
				return 2 * (base + altezza);
			}
		};
		System.out.println(perimetro2.calcola(4, 3));
		
//		c) LAMBDA: molto semplici ed essenziali
		CalcoloGeometrico perimetro3 = (base, altezza) -> 2 * (base + altezza);
		System.out.println(perimetro3.calcola(4, 3));
		
//   	SINTASSI LAMBDA FUNCTION
//		(parametri) -> espressione   // return è implicito
//		(parametri) -> {istruzioni; return}  //nel caso in cui ho più istruzioni, se ci sono le graffe allora il return è obbligatorio
//      ATT: si possono omettere i tipi
		
		CalcoloGeometrico areaTriangolo = (base, altezza) -> base * altezza / 2;
		System.out.println("L'area del triangolo vale: " + areaTriangolo.calcola(5, 6));
		
		CalcoloGeometrico ipotenusa = (cateto1, cateto2) -> {
			double sommaQuad = Math.pow(cateto1, 2) + Math.pow(cateto2, 2);
			return Math.sqrt(sommaQuad);
		};
		System.out.println("L'ipotenusa vale: " + ipotenusa.calcola(6,8));
		
		CalcoloGeometrico areaEllisse = (semi1, semi2) -> Math.PI * semi1 * semi2;
		System.out.println("L'area dell'ellisse vale: " + areaEllisse.calcola(8, 4));
		
//		Passo l'interfaccia come parametro
		eseguiCalcolo("Perimetro", 5, 2, perimetro3);
		eseguiCalcolo("Area Triangolo", 9, 4, areaTriangolo);
		eseguiCalcolo("Mezza Ipotenusa", 6,8, (cat1, cat2) -> Math.sqrt((Math.pow(cat1, 2) + Math.pow(cat2,2)))/2);
		
//		Utilizzo metodi static e default dichiarati in CalcoloGeometrico
		System.out.println(areaTriangolo.info(10, 3));
		CalcoloGeometrico areaRett = CalcoloGeometrico.areaRettangolo(); //Scritto poco
		System.out.println(areaRett.info(6, 9));
		
		
// 		INTERFACCE FUNZIONALI BUILT IN
		
		//Premessa: posso dire che un Rettangolo E' UNA FIGURAGEOMETRICA (Rettangolo è un sottotipo di FiguraGeometrica)
		FiguraGeometrica f1 = new Rettangolo(10, 5); //UPCASTING; sto ereditando solo il tipo, cioè il contratto poi Rettangolo specifica i metodi
		f1.calcolaArea();
		f1.calcolaPerimetro();
		System.out.println(f1.presentaFigura());
		
		FiguraGeometrica f2 = new Cerchio(3);
		f2.calcolaArea();
		f2.calcolaPerimetro();
		System.out.println(f2.presentaFigura());
		
		System.out.println("===== INTERFACCE FUNZIONALI BUILT-IN =====");
		//Creo una lista di Figure Geometriche
		List<FiguraGeometrica> figure = new ArrayList<>();
		figure.add(f1);
		figure.add(f2);
		figure.add(new Cerchio(8));
		figure.add(new Rettangolo(2, 3));
		
		//USO LE INTERFACCE FUNZIONALI BUILT-IN
		//Predicate<T>   test()    si usa nei filtri per capire se un oggetto va bene o no
		//Function<T,R>  apply()	   trasforma T in R
		//Consumer<T>    accept()  fa qualcosa con T (stampa, salva, modifica)
		//Supplier<T>	 get()     Dammi un elemento T (crea)

//  	    Lo uso nei filtri e voglio ottenere una figura "grande", cioè con un'area maggiore di 20
		Predicate<FiguraGeometrica> grande = f -> f.calcolaArea() > 20;
//		System.out.println(grande.test(figure.get(3)));

		Function<FiguraGeometrica, String> descrizione = f -> f.presentaFigura();
//		System.out.println(descrizione.apply(f1));
		
		Consumer<String> stampa = testo -> System.out.println(" > " + testo);
//		stampa.accept(descrizione.apply(f1));	
		
		Supplier<FiguraGeometrica> quadratoUnitario = () -> new Rettangolo(1, 1);
//		FiguraGeometrica nuovaFigura = quadratoUnitario.get();
//		nuovaFigura.calcolaArea();
//		nuovaFigura.calcolaPerimetro();
//		System.out.println(nuovaFigura.presentaFigura());
		
		System.out.println("Tutte le figure con area > 20");
		for(FiguraGeometrica f: figure) {
			if(grande.test(f)) {							//Predicate
				String testo = descrizione.apply(f);		//Function
				stampa.accept(testo);
			}
		}
	}
	
	
	//Costruisco un metodo static che avrà come parametro un'interfaccia funzionale
	static void eseguiCalcolo(String nome, double a, double b, CalcoloGeometrico calcolo) {
		System.out.println(nome + ": " + calcolo.calcola(a, b));
	}
	
}
