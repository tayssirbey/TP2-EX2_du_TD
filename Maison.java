package exercice3;

public class Maison {
	private String type;
	private String adr;
	private int nbchambre;
	private float surface;
	
	public Maison(String t, String a, int n) {
		type=t;
		adr=a;
		nbchambre=n;
	}
	public Maison(String t,String a, int n, float s) {
		type=t;
		adr=a;
		nbchambre=n;
		surface=s;
	}
	public void setSurface(float s) {
		surface=s;
	}
	public float calculPrix(float pmc) {
		return(pmc*surface);
	}
	public float calculPrix() {
		return(2100*surface);
	}
	public String toChaine () {
		return (type+" de "+surface+" m*2 a "+adr+" avec "+nbchambre+" chambres");
	}
	
	
	
	public static void main(String[] args) {
		Maison m1=new Maison("un duplex","tunis",4,210);
		Maison m2=new Maison("villa","nabeul",5);
		System.out.println(m1.toChaine());
		System.out.println(m2.toChaine());
		m2.setSurface(230);
		System.out.println("Prix de maison 1: "+m1.calculPrix(2100));
		System.out.println("Prix de maison 1: "+m1.calculPrix());
		System.out.println("Prix de maison 2: "+m2.calculPrix(2100));
		System.out.println("Prix de maison 2: "+m1.calculPrix());
		
	}
}
