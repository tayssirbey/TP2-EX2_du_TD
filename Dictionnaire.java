package exercice2;

public class Dictionnaire{
	
	private int nbMots;
	private MotDico[] dico;
	private String nom;
	
	public Dictionnaire(String nom){
		this.nom=nom;
		this.dico= new MotDico[100];
		this.nbMots=0;
	}
	public void ajouterMot(MotDico m) {
		dico[nbMots]=m;
		nbMots++;
	}
	public void supprimerMot(String ch) {
		for(int i=0;i<nbMots;i++) {
			if(dico[i].getMot().equals(ch)) {
				dico[i]=dico[i+1];
			}
		}
		nbMots--;
	}
	public int chercherMot(String ch) {
		for (int i=0;i<nbMots;i++) {
			if(dico[i].getMot().equals(ch)) {
				return i;
			}
		}
		return -1;
	}

	public void listerDico() {
		for(int i=0;i<nbMots;i++) {
			System.out.println(dico[i].getMot()+" : "+dico[i].getDefinition());
		}
	}
	public int nbSynonymes(MotDico m) {
		int nbSyn=0;
		for (int i=0;i<nbMots;i++) {
			if(dico[i].synonyme(m)) {
				nbSyn++;
			}
		}
		return nbSyn;
	}	
}











 