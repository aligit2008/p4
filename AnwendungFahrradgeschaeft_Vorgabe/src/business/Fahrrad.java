package business;

import java.util.ArrayList;

public class Fahrrad {

    private String name;
    private String rahmennummer;
    private String fahrradtyp;
    private char damenHerrenKinder;

    // Java 5: Generics statt Array
    private ArrayList<String> groessen;

    // Konstruktor-SIGNATUR bleibt UNVERÄNDERT (Praktikum!)
    public Fahrrad(String name, String rahmennummer, String fahrradtyp,
                   char damenHerrenKinder, String[] groessen) {

        // wichtig für sauberes Verhalten & JUnit
    	if (groessen == null) {
        throw new IllegalArgumentException("Groessen dürfen nicht null sein");
    }
   
    	
  
    	
        this.name = name;
        this.rahmennummer = rahmennummer;
        this.fahrradtyp = fahrradtyp;
        this.damenHerrenKinder = damenHerrenKinder;

        setGroessenAusStringArray(groessen);
    }

    // Hilfsmethode: String[] → ArrayList<String>
    private void setGroessenAusStringArray(String[] groessenArray) {
        this.groessen = new ArrayList<>();

        for (String g : groessenArray) {
            this.groessen.add(g);
        }
    }

    public String getName() {
        return name;
    }

    public String getRahmennummer() {
        return rahmennummer;
    }

    public String getFahrradtyp() {
        return fahrradtyp;
    }

    public char getDamenHerrenKinder() {
        return damenHerrenKinder;
    }

    // Rückgabe der Liste (falls View/Model sie braucht)
    public ArrayList<String> getGroessen() {
        return groessen;
    }

    // for-each + StringBuilder (sauber & sicher)
    public String getGroessenAlsString(char trenner) {
        StringBuilder sb = new StringBuilder();

        for (String g : groessen) {
            sb.append(g).append(trenner);
        }

        // letztes Trennzeichen entfernen
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }

        return sb.toString();
    }

    // Ausgabe bleibt kompatibel zu CSV/TXT
    public String gibFahrradZurueck(char trenner) {
        return this.getName() + trenner
            + this.getRahmennummer() + trenner
            + this.getFahrradtyp() + trenner
            + this.getDamenHerrenKinder() + trenner + "\n"
            + this.getGroessenAlsString(trenner) + "\n";
    }
}
