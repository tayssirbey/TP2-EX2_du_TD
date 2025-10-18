package exercice2;

public class Compte {
	private int numero;
	private double solde=0;
	public static int compteur=0;
	
	public Compte() {
		compteur++;
		this.numero=compteur;
		solde=0;
	}
	public Compte(double solde) {
		this();
		this.solde=solde;
	}
	public void Deposer(float m) {
		solde+=m;
	}
	public void Retirer(float m) {
		solde-=m;
	}
	public double avoirSolde() {
		return(solde);
	}
	public int getNumero() {
		return (numero);
	}
	public void transferer(float m, Compte c) {
		Retirer(m);
		c.solde+=m;
	}
	
}
