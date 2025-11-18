package domini;

/* AQUESTA CLASSE NO ES POT MODIFICAR */

public class Personatge implements Comparable<Personatge>{
    private final String nom;
    private final String joc;

    public Personatge(String nom, String joc) {
        this.nom = nom;
        this.joc = joc;
    }

    public String getJoc() { return joc; }

    @Override
    public String toString() {
        return nom + " (" + joc + ")";
    }

    @Override
    public int compareTo(Personatge other) {
        return this.nom.compareToIgnoreCase(other.nom);
    }
}
