import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Recnik {
	private List<String> reci = new ArrayList<>();
    private Random random = new Random();
    
    
    public Recnik() {
    	String[] pocetne = { "pesma", "grana", "slova", "ptica", "vrata", "radio", "mesto",
                "dugme", "sunce", "ribar", "život", "pismo", "glava", "kruna", "lopta",
                "mleko", "narod", "trava", "banka", "motor", "tabla", "prsti", "sreća",
                "ulica", "cveće", "pesak", "vreme", "zubar", "array", "plava" };
    	
    	for (String r : pocetne) {
            dodajRec(r);
        }
    }
    
    public void dodajRec(String rec) {
        if (rec == null || rec.length() != Igra.DUZINA_RECI) {
            throw new IllegalArgumentException("Rec mora imati " + Igra.DUZINA_RECI + " slova.");
        }
        reci.add(rec.toLowerCase());
    }
    public String nasumicnaRec() {
        return reci.get(random.nextInt(reci.size()));
    }
    
    public boolean sadrzi(String rec) {
        return reci.contains(rec.toLowerCase());
    }
}
