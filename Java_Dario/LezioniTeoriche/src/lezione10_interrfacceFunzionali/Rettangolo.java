package lezione10_interrfacceFunzionali;

public class Rettangolo implements FiguraGeometrica {
	
	 private double lato1;
	 private double lato2;
	 
	 private double area, perimetro;

	 public Rettangolo(double lato1, double lato2) {
		this.lato1 = lato1;
		this.lato2 = lato2;
	 }

	 @Override
	 public double calcolaArea() {
		this.area = lato1 * lato2 ;
		return this.area;
	 }

	 @Override
	 public double calcolaPerimetro() {
		 this.perimetro = 2* ( lato1 + lato2);
		 return this.perimetro;
	 }

	 @Override
	 public String presentaFigura() {
		return "Il rettangolo ha area di " + this.area + " e perimetro " + this.perimetro;
	 }

	 
	 
}
