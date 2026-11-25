
public class TacnoSlovo extends Slovo {

	public TacnoSlovo(char vrednost) {
        super(vrednost);
    }
	@Override
    public String prikazi() {
        return "[" + getVrednost() + "]";
    }
	@Override
    public String opis() {
        return "je na mestu";
    }
}
