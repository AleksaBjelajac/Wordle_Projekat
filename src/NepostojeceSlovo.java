
public class NepostojeceSlovo extends Slovo{
	
	public NepostojeceSlovo(char vrednost) {
		super(vrednost);
	}
	
	@Override
	public String prikazi() {
		return " " + getVrednost() + " ";
	}
	
	
	@Override
	public String opis() {
		return "Slovo ne postoji u reči";
	}

}
