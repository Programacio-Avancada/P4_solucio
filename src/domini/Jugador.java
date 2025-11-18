package domini;

import domini.estructuraSequencia.SecuenciaEnllacada;

/* AQUESTA CLASSE NO ES POT MODIFICAR */

public class Jugador implements Comparable<Object> {
    private final String nom;
    private SecuenciaEnllacada secuenciaEnllacada; // seqüència enllaçada dels personatges del jugador

    public Jugador(String nom) {
        this.nom = nom;
        this.secuenciaEnllacada = new SecuenciaEnllacada();
    }

    public SecuenciaEnllacada getPersonatges() { return secuenciaEnllacada; }

    @Override
    public int compareTo(Object altre) {
        if( altre instanceof Jugador)
            return this.nom.compareToIgnoreCase(((Jugador)altre).nom);
        return this.nom.compareToIgnoreCase(altre.toString());
    }

    @Override
    public String toString() {
        return nom;
    }
}

