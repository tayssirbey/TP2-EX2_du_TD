package exercice2;

public class Banque {

	public static void main(String[] args) {
		Compte co1= new Compte();
		Compte co2= new Compte();
		Compte co3= new Compte();
		System.out.println("Compte numero: "+co1.getNumero()+", Solde du compte: "+co1.avoirSolde());
		System.out.println("Compte numero: "+co2.getNumero()+", Solde du compte: "+co2.avoirSolde());
		co1.Deposer(1200);
		co2.Deposer(500);
		System.out.println(co1.avoirSolde()+"DT");
		System.out.println(co2.avoirSolde()+"DT");
		co2.transferer(700,co1);
		System.out.println("Salaire du compte 1 apres transfert: "+co1.avoirSolde()+"DT");
		System.out.println("Salaire du compte 2 apres transfert: "+co2.avoirSolde()+"DT");
		System.out.println("Compte 2 est en rouge, son solde: "+co2.avoirSolde()+"DT");
		Compte[] Tab=new Compte[3];
		Tab[0]=co1;
		Tab[1]=co2;
		Tab[2]=co3;
		for(int i=0;i<Tab.length;i++) {
			System.out.println("Compte numero: "+Tab[i].getNumero()+", Son solde: "+Tab[i].avoirSolde());
		}
	}

}
