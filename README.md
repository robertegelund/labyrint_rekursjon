# Labyrint med rekursjon

Skoleoppgave (Oblig 7) i Java: programmet leser en labyrint fra fil, lar brukeren velge en startrute og finner alle åpninger (utganger) som kan nås derfra med rekursivt søk. Til slutt skrives den korteste utveien ut.

## Klasser

| Klasse | Rolle |
|---|---|
| `Oblig7` | Hovedprogram: leser filnavn fra kommandolinjen og spør etter startkoordinater |
| `Labyrint` | Leser filen, bygger rutenettet og kobler naboruter |
| `Rute` | Abstrakt superklasse for en rute, med det rekursive søket |
| `HvitRute` | Åpen rute det går an å gå gjennom |
| `SortRute` | Vegg |
| `Aapning` | Hvit rute i kanten av labyrinten, altså en utgang |

## Filformat

Første linje er antall rader og kolonner. Deretter følger labyrinten, der `#` er vegg og `.` er åpen rute. Sju eksempler ligger i `labyrinter/`.

```
8 9
###.#####
#.....#.#
...
```

## Kjøre programmet

Krever bare en JDK.

```bash
javac -d out *.java
java -cp out Oblig7 labyrinter/1.in
```

Skriv inn startruten som `<rad> <kolonne>` (for eksempel `1 1`), eller `-1` for å avslutte. Eksempel:

```
Aapning(er):
(0, 3)

Korteste utvei fra koordinatene du skrev inn:
(1, 1) -> (1, 2) -> (1, 3) -> (0, 3)
```

## Kjente begrensninger

- I labyrinter med sykler skrives en åpning ut én gang per vei dit, så utskriften kan bli svært lang for store labyrinter. Det følger av hvordan oppgaven ber om at søket skal fungere.
- Starter du i en åpning, stopper søket der uten å lete etter andre åpninger.
