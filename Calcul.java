package exercice1;

public class Calcul {
	public static void main(String[] args) {
		System.out.println(Entier.factoriel(3));
		Entier e1= new Entier();
		System.out.println(e1.factoriel(3));
		
		System.out.println(Entier.absolu(5));
		Entier e2= new Entier();
		System.out.println(e2.absolu(-5));
		
		Entier.comparer(5,7);
		Entier.comparer(5,5);
		Entier.comparer(7,5);
		
		Entier.premier(3);
		Entier.premier(4);
		
		Entier.valeur++;
		System.out.println(Entier.valeur);
		Entier e3= new Entier();
		e3.valeur++;
		System.out.println(e3.valeur);
	}
	
}
