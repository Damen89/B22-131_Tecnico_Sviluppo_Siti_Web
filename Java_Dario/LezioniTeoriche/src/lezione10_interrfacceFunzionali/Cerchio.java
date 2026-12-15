package lezione10_interrfacceFunzionali;

public class Cerchio implements FiguraGeometrica{
	
	private double raggio;
	private double area, perimetro;
	
	public Cerchio(double raggio) {
		this.raggio = raggio;
	}

	@Override
	public double calcolaArea() {
		this.area = Math.PI * raggio * raggio; 
		return this.area;
	}

	@Override
	public double calcolaPerimetro() {
		this.perimetro = Math.PI * 2 * raggio;
		return this.perimetro;  
	}

	@Override
	public String presentaFigura() {
		// TODO Auto-generated method stub
		return "Cerchio di area: " + area + " e perimetro " + perimetro;
	}

	
	

}
