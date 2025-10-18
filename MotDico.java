package exercice2;

public class MotDico {
	
	public static int num=0;
	private String mot;
	private String definition;
	
	public String getMot() {
		return mot;
	}
	public String getDefinition() {
		return definition;
	}
	public void setDefinition(String s) {
		definition=s;
	}
	public void setMot(String s) {
		mot=s;
	}
	public boolean synonyme(MotDico m) {
		if(definition.equals(m.definition)) {
			return true;
		}else {
			return false;
		}
	}
}
