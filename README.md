Program nasumicno bira tajnu rec od 5 slova. Igrac ima 5 pokusaja da je pogodi. Moze da unese bilo koju rec od 5 slova. 
Posle svakog pokusaja program poredi svako slovo sa tajnom recju i ispise sta je sa njim, a tabla prikazuje sve prethodne pokusaje.


Struktura:
src/
 |- Main.java            ulazna tacka, glavna petlja igre
 |- Igra.java            logika igre, ocenjivanje, lista pokusaja
 |- Recnik.java          lista reci i izbor tajne reci
 |- Pokusaj.java         jedan pokusaj i ocena svakog slova
 |- Prikazivo.java       interfejs
 |- Slovo.java           apstraktna klasa
 |- TacnoSlovo.java      naslednik klase Slovo
 |- PogresnoMesto.java   naslednik klase Slovo
 |- NepostojeceSlovo.java naslednik klase Slovo

 Klase:
 Main - cita unos preko Scanner-a i vodi igru dok se ne zavrsi.
Igra - cuva tajnu rec i listu pokusaja, proverava unos i ocenjuje slova u dva prolaza (prvo tacna mesta, zatim slova na pogresnom mestu), sto ispravno resava ponovljena slova.
Recnik - cuva reci u listi i bira nasumicnu tajnu rec.
Pokusaj - cuva unetu rec i listu ocenjenih slova, zna da li je pogodjen.
Prikazivo - interfejs sa metodom prikazi().
Slovo - apstraktna klasa jednog slova sa apstraktnim metodama prikazi() i opis().
TacnoSlovo, PogresnoMesto, NepostojeceSlovo - tri vrste ocenjenog slova, svaka se prikazuje i opisuje drugacije.

Aleksa Bjelajac SI 32/24
