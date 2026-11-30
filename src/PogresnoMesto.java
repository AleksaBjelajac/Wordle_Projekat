
public class PogresnoMesto extends Slovo 
{
	public PogresnoMesto(char vrednost) {
        super(vrednost);
    }
	
	 @Override
	    public String prikazi() {
	        return "(" + getVrednost() + ")";
	    }
	 
	 @Override
	    public String opis() {
	        return "postoji u reci, ali nije na pravom mestu";
	    }
	 
}
