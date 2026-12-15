package lezione11_ENUM;

public enum Operazione {
	
	SOMMA{
		public double calcola(double x, double y) {
			return x + y;
		}
	},
	
	PRODOTTO{
		public double calcola(double x, double y) {
			return x * y;
		}
	};

	public abstract double calcola(double x, double y);
}
