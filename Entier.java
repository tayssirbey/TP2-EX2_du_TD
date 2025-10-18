package exercice1;

public class Entier {
	static int valeur=0;
	public static int factoriel(int n) {
		int resultat=1;
		for(int i=1;i<=n;i++) {
			resultat*=i;
		}
		return resultat;
	}
	public static int absolu(int n) {
		if(n<0) {
			return (-n);
		}else {
			return (n);
		}
	}
	public static void comparer(int e1, int e2) {
		if(e1<e2) {
			System.out.println("e2 est superieur a e1");
		}else if(e1>e2) {
			System.out.println("e2 est inferieur a e1");
		}else {
			System.out.println("e1 et e2 sont egaux");
		}
	}
	public static void premier(int n) {
		int nbDiviseurs=0;
		for (int i=1;i<=n;i++) {
			if (n%i==0) {
				nbDiviseurs++;
			}
		}
		if (nbDiviseurs==2) {
			System.out.println("Nombre premier");
		}
		else {
			System.out.println("Nombre n'est pas premier");
		}
	}
	
	
}
