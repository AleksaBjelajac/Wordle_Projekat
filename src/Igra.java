import java.util.ArrayList;
import java.util.List;
public class Igra {

	public static final int DUZINA_RECI = 5;
    public static final int MAX_POKUSAJA = 5;
	
    
    private String tajnaRec;
    private Recnik recnik;
    private List<Pokusaj> pokusaji = new ArrayList<>();
    
    
    public Igra(Recnik recnik) {
        if (recnik == null) {
            throw new IllegalArgumentException("Recnik ne sme biti null.");
        }
        this.recnik = recnik;
        this.tajnaRec = recnik.nasumicnaRec();
    }
    
    public String getTajnaRec() {
        return tajnaRec.toUpperCase();
    }

    public int brojPokusaja() {
        return pokusaji.size();
    }
    public boolean jePobeda() {
        return !pokusaji.isEmpty() && pokusaji.get(pokusaji.size() - 1).jePogodjen();
    }

    public boolean jeKraj() {
        return jePobeda() || pokusaji.size() >= MAX_POKUSAJA;
    }

    public Pokusaj pogadjaj(String rec) {
        if (jeKraj()) {
            throw new IllegalStateException("Igra je zavrsena.");
        }
        rec = rec.trim().toLowerCase();
        if (rec.length() != DUZINA_RECI) {
            throw new IllegalArgumentException("Rec mora imati tacno " + DUZINA_RECI + " slova.");
        }
        for (int i = 0; i < rec.length(); i++) {
            if (!Character.isLetter(rec.charAt(i))) {
                throw new IllegalArgumentException("Rec sme da sadrzi samo slova.");
            }
        }
        Pokusaj p = new Pokusaj(rec, oceni(rec));
        pokusaji.add(p);
        return p;
    }
    
    
    private List<Slovo> oceni(String rec) {
        Slovo[] rez = new Slovo[DUZINA_RECI];
        boolean[] iskoristeno = new boolean[DUZINA_RECI];
    
    
    for (int i = 0; i < DUZINA_RECI; i++) {
        if (rec.charAt(i) == tajnaRec.charAt(i)) {
            rez[i] = new TacnoSlovo(rec.charAt(i));
            iskoristeno[i] = true;
        }
}
    
    for (int i = 0; i < DUZINA_RECI; i++) {
        if (rez[i] != null) {
            continue;
        }
        boolean nadjeno = false;
        for (int j = 0; j < DUZINA_RECI; j++) {
            if (!iskoristeno[j] && tajnaRec.charAt(j) == rec.charAt(i)) {
                iskoristeno[j] = true;
                nadjeno = true;
                break;
            }
        }
        rez[i] = nadjeno ? new PogresnoMesto(rec.charAt(i)) : new NepostojeceSlovo(rec.charAt(i));
    }
    List<Slovo> lista = new ArrayList<>();
    for (Slovo s : rez) {
        lista.add(s);
    }
    return lista;
}
    public void prikaziTablu() {
        System.out.println();
        for (int i = 0; i < MAX_POKUSAJA; i++) {
            if (i < pokusaji.size()) {
                System.out.println((i + 1) + ".  " + pokusaji.get(i).prikazi());
            } else {
                System.out.println((i + 1) + ".   _   _   _   _   _");
            }
        }
        System.out.println();
    }
    
    }
