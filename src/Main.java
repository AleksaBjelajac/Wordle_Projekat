import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Igra igra = new Igra(new Recnik());
        Scanner sc = new Scanner(System.in);

        System.out.println("=== WORDLE ===");
        System.out.println("Pogodi rec od " + Igra.DUZINA_RECI + " slova. Imas " + Igra.MAX_POKUSAJA + " pokusaja.");
        System.out.println("[A] = tacno slovo i mesto, (A) = slovo postoji ali nije na mestu, A = nema ga u reci");
        igra.prikaziTablu();

        while (!igra.jeKraj()) {
            System.out.print("Unesi rec: ");
            String unos = sc.nextLine();
            try {
                Pokusaj p = igra.pogadjaj(unos);
                System.out.println();
                System.out.print(p.opis());
                igra.prikaziTablu();
            } catch (IllegalArgumentException e) {
                System.out.println("Greska: " + e.getMessage());
            }
        }

        if (igra.jePobeda()) {
            System.out.println("Bravo! Pogodio si za " + igra.brojPokusaja() + " pokusaja.");
        } else {
            System.out.println("Kraj igre. Tacna rec je: " + igra.getTajnaRec());
        }
        sc.close();
    }

	}


