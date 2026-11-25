public abstract class Slovo implements Prikazi {

    private char vrednost;

    public Slovo(char vrednost) {
        setVrednost(vrednost);
    }
    public char getVrednost() {
        return vrednost;
    }

    public void setVrednost(char vrednost) {
        if (!Character.isLetter(vrednost)) {
            throw new IllegalArgumentException("Dozvoljena su samo slova.");
        }
        this.vrednost = Character.toUpperCase(vrednost);
    }
    @Override
    public abstract String prikazi();
    
    public abstract String opis();
    }