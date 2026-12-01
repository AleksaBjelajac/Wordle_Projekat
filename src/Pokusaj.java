import java.util.ArrayList;
import java.util.List;


public class Pokusaj implements Prikazi {

	private String rec;
    private List<Slovo> slova;
    
    
    public Pokusaj(String rec, List<Slovo> slova) {
        setRec(rec);
        setSlova(slova);
    }
    
    public String getRec() {
        return rec;
    }
    
    public void setRec(String rec) {
        if (rec == null || rec.length() != Igra.DUZINA_RECI) {
            throw new IllegalArgumentException("Rec mora imati " + Igra.DUZINA_RECI + " slova.");
        }
        this.rec = rec;
    }

    public List<Slovo> getSlova() {
        return new ArrayList<>(slova);
    }
    
    public void setSlova(List<Slovo> slova) {
        if (slova == null || slova.size() != Igra.DUZINA_RECI) {
            throw new IllegalArgumentException("Pokusaj mora imati " + Igra.DUZINA_RECI + " ocenjenih slova.");
        }
        this.slova = new ArrayList<>(slova);
    }
    
    public boolean jePogodjen() {
        for (Slovo s : slova) {
            if (!(s instanceof TacnoSlovo)) {
                return false;
            }
        }
        return true;
    }
    
    public String opis() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < slova.size(); i++) {
            Slovo s = slova.get(i); 
            sb.append((i + 1)).append(". slovo ").append(s.getVrednost())
              .append(" - ").append(s.opis()).append("\n");
        }
        return sb.toString();
    }
    
    @Override
    public String prikazi() {
        StringBuilder sb = new StringBuilder();
        for (Slovo s : slova) {
            sb.append(s.prikazi()).append(" "); // polimorfizam
        }
        return sb.toString();
    }
    
}
