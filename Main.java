package exercice2;

public class Main {

	public static void main(String[] args) {
		Dictionnaire Larousse=new Dictionnaire("Larousse");
		
		MotDico mot1= new MotDico();
		mot1.setMot("carrotte");
		mot1.setDefinition("légumes");
		MotDico mot2= new MotDico();
		mot2.setMot("banane");
		mot2.setDefinition("fruits");
		MotDico mot3= new MotDico();
		mot3.setMot("ananas");
		mot3.setDefinition("fruits");
		Larousse.ajouterMot(mot1);
		Larousse.ajouterMot(mot2);
		Larousse.ajouterMot(mot3);
		
		System.out.println("Dictionnaire Larousse: ");
		Larousse.listerDico();
		
		System.out.println("Recherche d'un mot inexistant: "+Larousse.chercherMot("kiwi"));
		
		int p=Larousse.chercherMot("ananas");
		System.out.println("Position d'un mot existant: "+p);
		
		System.out.println("Nombre de synonymes de Banane: "+Larousse.nbSynonymes(mot2)+" mots ont la meme définition\n");
		
		Larousse.supprimerMot("banane");
		System.out.println("Dictionnaire Larousse aprés suppression du mot: ");
		Larousse.listerDico();
	}

}
