package lezione09_interfacce;

public class TesterForme {
	public static void main(String[] args) {
		
		Cerchio c = new Cerchio(5.6);
		c.calcolaArea();
		c.calcolaPerimetro();
		System.out.println(c.presentaForma());
		
		Quadrato q = new Quadrato(6.4);
		q.calcolaArea();
		q.calcolaPerimetro();
		System.out.println(q.presentaForma());
		
		Rettangolo r = new Rettangolo(7.2, 6.2);
		r.calcolaArea();
		r.calcolaPerimetro();
		System.out.println(r.presentaForma());
		
		Quadrato q1 = new Quadrato(5);
		Quadrato q2 = new Quadrato(5.00001);
		
//		q1.calcolaArea();
//		q1.calcolaPerimetro();
		
		int res = q1.compareTo(q2);
		if(res == 0) {
			System.out.println("I due quadrati sono uguali");
		}else {
			System.out.println("I due quadrati sono diversi");
		}
		q1.metodoNuovo();
	}
}
